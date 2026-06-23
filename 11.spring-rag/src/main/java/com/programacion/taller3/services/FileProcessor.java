package com.programacion.taller3.services;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Component;

import java.io.File;
import java.util.List;

@Component
public class FileProcessor {

    public List<Document> procesar(File file) {
        Resource resource = new FileSystemResource(file);
        PagePdfDocumentReader reader = new PagePdfDocumentReader(resource);

        List<Document> documents = reader.get();

        System.out.println("documentos creados = " + documents.size());

        System.out.println("pagina 0");
        System.out.println(documents.get(2));

        return documents;

    }
}
