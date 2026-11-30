package com.entrelinhas.api.service;

import com.entrelinhas.api.dto.OllamaRequest;
import com.entrelinhas.api.dto.OllamaResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class OllamaClient {

    @Value("${ollama.url}")
    private String url;

    @Value("${ollama.model}")
    private String model;

    private final RestClient restClient;

    public OllamaClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public String generate(String prompt) {

        System.out.println("Enviando prompt para o Ollama...");

        Map<String, Object> options = Map.of(
                "temperature", 0.1,
                "num_ctx", 8192
        );

        OllamaRequest request =
                new OllamaRequest(model, prompt, false, "json", options);

        OllamaResponse response =
                restClient.post()
                        .uri(url)
                        .body(request)
                        .retrieve()
                        .body(OllamaResponse.class);

        System.out.println("Resposta recebida.");

        return response.getResponse();
    }

}