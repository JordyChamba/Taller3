package com.programacion.taller3.mcp;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

@Service
public class MyServiceTools {
    @McpTool(description = "Add two numeric values")
    public String sumar(
            @McpToolParam(description = "First value to add") String a,
            @McpToolParam(description = "Second value to add") String b
    ) {
        double result = Double.parseDouble(a) + Double.parseDouble(b);
        return String.valueOf(result);
    }
}
