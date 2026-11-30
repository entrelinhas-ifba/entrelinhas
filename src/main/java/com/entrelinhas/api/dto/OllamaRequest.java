package com.entrelinhas.api.dto;

import lombok.Data;

import java.util.Map;

@Data
public class OllamaRequest {

    private String model;
    private String prompt;
    private boolean stream;
    private String format;
    private Map<String, Object> options;

    public OllamaRequest() {
    }

    public OllamaRequest(String model, String prompt, boolean stream,
                         String format, Map<String, Object> options) {
        this.model = model;
        this.prompt = prompt;
        this.stream = stream;
        this.format = format;
        this.options = options;
    }
}