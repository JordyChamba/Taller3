package com.programacion.taller3;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;
import dev.langchain4j.service.AiServices;
import dev.langchain4j.service.SystemMessage;

import java.time.LocalDate;

class Herramienta {

    @Tool("Obtiene la fecha y hora actual")
    String obtenerFechaHora(){
        return LocalDate.now().toString();
    }

    @Tool("Calcula el area de si circulo dado su radio")
    String calcularAreaCirculo(@P("El radio del circulo") double radio){
        return String.valueOf(Math.PI * radio * radio);
    }
}

interface AsistenteTools {
    @SystemMessage("Eres un asistente legal en temas de educacion superior")
    String responder(String pregunta);
}


public class FunctionCallingMain {
    public static void main(String[] args) {
        var model = ChatMain.chatModel();

        var service = AiServices.builder(AsistenteTools.class)
                .chatModel(model)
                .tools(new Herramienta())
                .build();

        var respuesta = service.responder("qué hora es?");

        System.out.println(respuesta);
    }
}