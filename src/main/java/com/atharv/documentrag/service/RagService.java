package com.atharv.documentrag.service;
import java.util.*;

import java.nio.file.Path;

import org.springframework.stereotype.Service;

import com.atharv.documentrag.entity.Document;
import com.atharv.documentrag.model.ChunkEmbedding;
import com.atharv.documentrag.repository.DocumentRepository;

@Service
public class RagService {
    private final GeminiService geminiService;


    private final PdfExtractionService pdfExtractionService;


    private final DocumentRepository documentRepository;


    private final FileStorageService fileStorageService;


    private final EmbeddingService embeddingService;
    
    private final SimilarityService similarityService;

    private final ChunkingService chunkingService;
    public RagService(FileStorageService fileStorageService, DocumentRepository documentRepository, PdfExtractionService pdfExtractionService , GeminiService geminiService , ChunkingService chunkingService , EmbeddingService embeddingService , SimilarityService similarityService) {
        this.documentRepository = documentRepository;
        this.fileStorageService = fileStorageService;
        this.pdfExtractionService = pdfExtractionService;
        this.geminiService = geminiService;
        this.chunkingService = chunkingService;
        this.embeddingService = embeddingService;
        this.similarityService = similarityService;


        

    }

    public String askQuestion(String documentId, String question){
    Document document = documentRepository.findByDocumentId(documentId);
    if( document == null ){
        throw new RuntimeException("Document not found");
    }


    Path path = fileStorageService.getFilePath(document.getStoredFileName());
    String extractedText = pdfExtractionService.extractTextFromPdf(path);

    List<String> chunks = chunkingService.chunkText(extractedText);
    List<ChunkEmbedding> chunkEmbeddings = new ArrayList<>();

    for(String chunk : chunks){
        List<Float> embedding = embeddingService.generateEmbedding(chunk);
        ChunkEmbedding chunkEmbedding = new ChunkEmbedding(chunk, embedding);
        chunkEmbeddings.add(chunkEmbedding);


    }
        List<Float> questionEmbedding = embeddingService.generateEmbedding(question);
        
        

        List<ChunkEmbedding> relevantChunks =
        similarityService.findTopKChunks(
                questionEmbedding,
                chunkEmbeddings,
                3
        );

        

        
        
  
    
    StringBuilder context = new StringBuilder();

    for(ChunkEmbedding chunk : relevantChunks){
        context.append(chunk.getChunk()).append("\n\n");
    }
    
    

    return geminiService.generateAnswer(question, context.toString())  ;
    
    }


    

    




    
}
