package com.programacion.taller3.config;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;

@Configuration
public class QdrantCollectionConfig {

    @Value("${spring.ai.vectorstore.qdrant.collection-name}")
    String collectionName;

    @PostConstruct
    public void init() {
        var rest = new RestTemplate();
        var url = "http://localhost:6333/collections/%s".formatted(collectionName);

        try {
            rest.getForEntity(url, String.class);
            System.out.println("Colección '" + collectionName + "' ya existe en Qdrant");
        } catch (Exception e) {
            var body = "{\"vectors\": {\"size\": 384, \"distance\": \"Cosine\"}}";
            var headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            rest.exchange(url, HttpMethod.PUT, new HttpEntity<>(body, headers), String.class);
            System.out.println("Colección '" + collectionName + "' creada en Qdrant");
        }
    }
}
