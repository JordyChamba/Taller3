package com.programacion.taller3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.ai.model.openai.autoconfigure.OpenAiEmbeddingAutoConfiguration;

@SpringBootApplication(exclude = { OpenAiEmbeddingAutoConfiguration.class })
public class SpringAiRagMain {
    public static void main(String[] args) {
        System.setProperty("ai.djl.pytorch.prefers_cpu", "true");
        SpringApplication.run(SpringAiRagMain.class, args);
    }
}