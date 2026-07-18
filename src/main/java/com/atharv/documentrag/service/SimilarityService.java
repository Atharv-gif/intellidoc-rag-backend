package com.atharv.documentrag.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.stereotype.Service;

import com.atharv.documentrag.model.ChunkEmbedding;

@Service
public class SimilarityService {

    public double cosineSimilarity(List<Float> vector1, List<Float> vector2) {

        double dotProduct = 0.0;
        double magnitude1 = 0.0;
        double magnitude2 = 0.0;

        for (int i = 0; i < vector1.size(); i++) {

            dotProduct += vector1.get(i) * vector2.get(i);

            magnitude1 += Math.pow(vector1.get(i), 2);

            magnitude2 += Math.pow(vector2.get(i), 2);
        }

        magnitude1 = Math.sqrt(magnitude1);
        magnitude2 = Math.sqrt(magnitude2);

        return dotProduct / (magnitude1 * magnitude2);
    }

    public List<ChunkEmbedding> findTopKChunks(
            List<Float> questionEmbedding,
            List<ChunkEmbedding> chunkEmbeddings,
            int k) {

        for (ChunkEmbedding chunk : chunkEmbeddings) {

            double similarity =
                    cosineSimilarity(questionEmbedding,
                            chunk.getEmbedding());

            chunk.setSimilarityScore(similarity);
        }

        chunkEmbeddings.sort(
                Comparator.comparingDouble(
                        ChunkEmbedding::getSimilarityScore)
                        .reversed());

        return chunkEmbeddings.subList(
                0,
                Math.min(k, chunkEmbeddings.size()));
    }

}