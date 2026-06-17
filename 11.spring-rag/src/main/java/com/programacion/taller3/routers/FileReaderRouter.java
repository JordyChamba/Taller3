package com.programacion.taller3.routers;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FileReaderRouter extends RouteBuilder {

    // Cambiamos la ruta por defecto hacia tu carpeta de PDFs con la sintaxis correcta para Camel
    @Value("${app.files.inbound:C:/Users/fing.labcom/Music/Taller3/11.spring-rag/pdf}")
    String inboundPath;

    @Override
    public void configure() throws Exception {

        String from = "file:%s?antInclude=*.pdf&delay=1000&move=procesados".formatted(inboundPath);

        from(from)
                .log("Archivo leído: ${header.CamelFileName}")
                .bean("fileProcessor")
                .bean("transformerProcessor")
                .bean("embeddingProcessor")
        ;
    }
}