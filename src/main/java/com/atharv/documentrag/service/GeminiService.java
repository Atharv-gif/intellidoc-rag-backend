package com.atharv.documentrag.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.google.genai.Client;
import com.google.genai.types.ContentEmbedding;
import com.google.genai.types.EmbedContentResponse;
import com.google.genai.types.GenerateContentResponse;

import jakarta.annotation.PostConstruct;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private Client client;

    @PostConstruct
    public void init() {
        client = Client.builder()
                .apiKey(apiKey)
                .build();
    }

    public String generateAnswer(String question, String context) {

        String prompt = """
                You are a helpful AI assistant.

                Answer the user's question using the provided context and also add the extra knowledge and details from your model as well.

                Context:
                %s

                Question:
                %s
                """.formatted(context, question);

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.5-flash",
                        prompt,
                        null
                );

        return response.text();
    }

    public List<Float> generateEmbedding(String chunk) {

        EmbedContentResponse response =
                client.models.embedContent(
                        "gemini-embedding-001",
                        chunk,
                        null
                );

        List<ContentEmbedding> embeddings =
                response.embeddings()
                        .orElseThrow(() ->
                                new RuntimeException("No embedding returned"));

                                
        return embeddings.get(0)
                .values()
                .orElseThrow(() ->
                        new RuntimeException("No vector values returned"));
    }

    public Client getClient() {
        return client;
    }
}