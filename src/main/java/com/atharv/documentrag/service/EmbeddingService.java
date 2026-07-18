package com.atharv.documentrag.service;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class EmbeddingService {

    private final GeminiService geminiService;

    public EmbeddingService(GeminiService geminiService){
        this.geminiService = geminiService;
    }


    public List<Float> generateEmbedding(String chunk){
        return geminiService.generateEmbedding(chunk);
    }

    
    
}
