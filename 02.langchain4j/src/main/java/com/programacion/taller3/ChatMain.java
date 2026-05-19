package com.programacion.taller3;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

public class ChatMain {

//    static String base_url = "https://api.groq.com/openai/v1";
//    static String key = System.getenv("GROQ_API_KEY");
//    static String model = "gemma-4-E4B-it-Q4_K_S.gguf";

    static String base_url = "http://localhost:8080";
    static String key = System.getenv("api-key-real");
    //static String model = "llama-2-7b-chat.Q4_0.gguf";
    static String model = "gemma-4-E4B-it-Q4_K_S.gguf";

    public static ChatModel chatModel() {

        return OpenAiChatModel.builder()
                .apiKey(key)
                .modelName(model)
                .baseUrl(base_url)
                .logRequests(true)
                .logResponses(true)
                .build();
    }

    public static void main(String[] args) {

        ChatModel chatModel = ChatMain.chatModel();
        var respuesta = chatModel.chat("Que es Langchain4J?");
        System.out.println("[respuesta]");
        System.out.println(respuesta);
    }
}