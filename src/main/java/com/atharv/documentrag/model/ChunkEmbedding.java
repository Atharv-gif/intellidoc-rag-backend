package com.atharv.documentrag.model;

import java.util.List;

public class ChunkEmbedding {

    private String chunk;
    private List<Float> embedding;
    private double similarityScore;

    public ChunkEmbedding(String chunk, List<Float> embedding) {
        this.chunk = chunk;
        this.embedding = embedding;
    }

    public String getChunk() {
        return chunk;
    }

    public void setChunk(String chunk) {
        this.chunk = chunk;
    }

    public List<Float> getEmbedding() {
        return embedding;
    }

    public void setEmbedding(List<Float> embedding) {
        this.embedding = embedding;
    }

    public double getSimilarityScore(){
        return similarityScore;
    }

    public void setSimilarityScore(double similarityScore) {
    this.similarityScore = similarityScore;
    }

}