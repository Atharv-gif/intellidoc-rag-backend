package com.atharv.documentrag.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.atharv.documentrag.service.RagService;


@RestController
@RequestMapping("/rag") 

public class RagController {

    private final RagService ragService;

    public RagController(RagService ragService ) {
        this.ragService = ragService;
    }


    @PostMapping("/ask")
    public String askQuestion(@RequestParam String documentId , @RequestParam String question){
        return ragService.askQuestion(documentId, question);
    }

    }
    
    
