package com.programacion.taller3.rest;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@RestController
public class ChatController {
    final ChatClient chatClient;

    @Value("classpath:/prompts/systemPrompt.st")
    Resource systemPrompt;

    @Value("classpath:/prompts/userPrompt.st")
    Resource userPrompt;

    @Autowired
    VectorStore vectorStore;

    public ChatController(ChatClient.Builder builder) {
        chatClient = builder
                .defaultAdvisors(
                        new SimpleLoggerAdvisor()
                )
                .build();
    }

    String searchDocuments(String query) {
        var request = SearchRequest.builder()
                .query(query)
                .topK(3)
                .build();
        var documents = vectorStore.similaritySearch(request);

        return documents.stream()
                .map(Document::getText)
                .reduce("", (a, b) -> a + System.lineSeparator() + b).trim();

    }

    @PostMapping(value = "/api/chat", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<String>> streamChat(@RequestBody ChatRequest request) {


        var message = request.message();
        if (message == null || message.isEmpty())
            throw new IllegalArgumentException("El chat no puede ser nulo.");


        // convertir la pregunta a vector
        // Buscar en la base vectorial
        // poner el contexto en el promt del system

        String contexto = searchDocuments(message);


//        Flux<ServerSentEvent<String>> tokens = chatClient.prompt()
//                .system(systemSpec ->
//                        systemSpec
//                                .text(systemPrompt)
//                                .param("normativa", contexto)
//                )
////                .user(userSpec ->
////                        userSpec.text(userPrompt)
////                                .param("question", request.message())
////                )
//                .user(message)
//                .stream()
//                .content()
//                .map(chunk -> ServerSentEvent.<String>builder(chunk)
//                        .event("token")
//                        .data(
//                                Base64.getEncoder().encodeToString(chunk.getBytes(StandardCharsets.UTF_8))
//                        )
//                        .build()
//                );

        var qaAdvisor = QuestionAnswerAdvisor.builder(vectorStore)
                .searchRequest(
                        SearchRequest.builder()
                                .query(message)
                                .topK(3)
                                .build()
                )
                .build();

        Flux<ServerSentEvent<String>> tokens = chatClient.prompt()
                .user(userSpec ->
                        userSpec.text(userPrompt)
                                .param("question", request.message())
                )
                .advisors(qaAdvisor)
                .stream()
                .content()
                .map(chunk -> ServerSentEvent.<String>builder(chunk)
                        .event("token")
                        .data(
                                Base64.getEncoder().encodeToString(chunk.getBytes(StandardCharsets.UTF_8))
                        )
                        .build()
                );

        Flux<ServerSentEvent<String>> done = Flux.just(ServerSentEvent.<String>builder()
                .event("done")
                .data("[DONE]")
                .build());


        return tokens.concatWith(done)
                .onErrorResume(err -> Flux.just(
                        ServerSentEvent.<String>builder()
                                .event("error")
                                .data(err.getMessage())
                                .build()
                ));
    }

}