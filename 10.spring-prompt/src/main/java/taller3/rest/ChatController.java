package taller3.rest;

import org.springframework.core.io.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@RestController
public class ChatController {

    private final ChatClient chatClient;


    @Value("classpath:/prompts/systemPrompt.st")
    private Resource systemPrompt;

    @Value("classpath:/prompts/userPrompt.st")
    private Resource userPrompt;

    public ChatController(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultAdvisors(
                        new SimpleLoggerAdvisor()
                )
                .build();
    }


    @PostMapping(value = "/chat", consumes = "application/json", produces = "text/plain")
    public String chat(@RequestBody ChatRequest request) throws Exception {
        String systemPromptText = StreamUtils.copyToString(systemPrompt.getInputStream(), StandardCharsets.UTF_8);
        String userPromptText = StreamUtils.copyToString(userPrompt.getInputStream(), StandardCharsets.UTF_8);

        return chatClient.prompt()
                .system(systemSpec -> systemSpec
                        .text(systemPromptText)
                )
                .user(userSpec -> userSpec
                        .text(userPromptText)
                        .param("question", request.message())
                )
                .call()
                .content();
    }

    @PostMapping(path="/api/chat", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<ServerSentEvent<String>> streamChat(@RequestBody ChatRequest request) throws Exception {

        var message = request.message();

        if(message == null || message.isBlank()) {
            throw new IllegalArgumentException("El mensaje no puede estar vacio");
        }

        String systemPromptText = StreamUtils.copyToString(systemPrompt.getInputStream(), StandardCharsets.UTF_8);
        String userPromptText = StreamUtils.copyToString(userPrompt.getInputStream(), StandardCharsets.UTF_8);

        Flux<ServerSentEvent<String>> tokens = chatClient.prompt()
                .system(systemSpec -> systemSpec
                        .text(systemPromptText)
                )
                .user(userSpec -> userSpec
                        .text(userPromptText)
                        .param("question", request.message())
                )
                .stream()
                .content()
                .map(chunk -> ServerSentEvent.<String>builder()
                        .event("token")
                        .data(
                                Base64.getEncoder().encodeToString(chunk.getBytes(StandardCharsets.UTF_8))
                        )
                        .build()
                );
        Flux<ServerSentEvent<String>> done = Flux.just(
                ServerSentEvent.<String>builder()
                        .event("done")
                        .data("[DONE]")
                        .build()
        );
        return tokens.concatWith(done)
                .onErrorResume(error -> Flux.just(
                        ServerSentEvent.<String>builder()
                                .event("error")
                                .data(error.getMessage())
                                .build()
                ));
    }
}