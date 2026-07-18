package com.atharv.documentrag.controller;

import java.io.IOException;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.atharv.documentrag.service.DocumentService;

@RestController
@RequestMapping("/documents")
public class DocumentController {


    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) { // making of object documentService 
        this.documentService = documentService;
    }

    @PostMapping("/upload") // here for the user to upload the document 
    public String uploadDocuments(@RequestParam MultipartFile file) throws IOException{
        return documentService.uploadDocument(file);
    }

    @GetMapping("/{id}") // here we will fetch id of the document 
    public String getDocumentId(@PathVariable String id){
        return "Document Id" + id;
    }

    @GetMapping("/all") // here we can fetch all the documents 
    public String getAllDocument(){
        return "All document fetched";
    }

    @DeleteMapping("/{id}") // document can deleted by id / particular document can be deleted 
    public String deleteDocumentByID(@PathVariable String id){
        return "Deleted id" + id;
    }
}