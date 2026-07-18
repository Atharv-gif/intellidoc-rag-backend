package com.atharv.documentrag.service;

import java.util.*;

import org.springframework.stereotype.Service;

@Service
public class ChunkingService {

    private static final int CHUNK_SIZE = 1000;

    private static final int CHUNK_OVERLAP = 200;

    public List<String> chunkText(String text) {

    List<String> chunks = new ArrayList<>();

    int start = 0;

    while (start < text.length()) {

        int end = Math.min(start + CHUNK_SIZE, text.length());

        String chunk = text.substring(start, end);

        chunks.add(chunk);

        if (end == text.length()) {
            break;
        }

        start = end - CHUNK_OVERLAP;
    }

    return chunks;
}
    
}
