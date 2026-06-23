package com.programacion.taller3.routers;

import com.programacion.taller3.services.TransformerProcessor;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class FileReaderRouter extends RouteBuilder {

    @Value("${app.files.inbound:/home/kaandradec/Documents/workspace/uce/taller3/springai/}")
    String inboundPath;

    @Override
    public void configure() throws Exception {
        String from = "file:%s?antInclude=*.pdf&delay=1000&move=procesados".formatted(inboundPath);
        from(from)
//            .routeId("file-reader-route")
            .log("Archivo leído: ${header.CamelFileName}")
                .bean("fileProcessor")
                .bean("transformerProcessor")
                .bean("embeddingProcessor")
//            .to("direct:processFile")
        ;
    }
}
