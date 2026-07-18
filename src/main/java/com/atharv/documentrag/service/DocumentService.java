package com.atharv.documentrag.service;
import java.io.IOException;
import java.util.UUID;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.atharv.documentrag.entity.Document;
import com.atharv.documentrag.repository.DocumentRepository;

@Service
public class DocumentService {

    private final FileStorageService fileStorageService;


    private final DocumentRepository documentRepository;
    public DocumentService(FileStorageService fileStorageService, DocumentRepository documentRepository) {
        this.fileStorageService = fileStorageService;
        this.documentRepository = documentRepository;
    }


    public String uploadDocument(MultipartFile file) throws IOException { // check file is empty or not
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("File is empty");
        }


        String fileName = file.getOriginalFilename(); // to validate file

        if (fileName == null ||
                (!fileName.endsWith(".pdf") && !fileName.endsWith(".txt") && !fileName.endsWith(".docx"))) {
            throw new RuntimeException("Invalid file type");
        }



        String documentId = UUID.randomUUID().toString(); // generates uuid
        
        Document document = new Document();
        document.setDocumentId(documentId);
        document.setOriginalFileName(file.getOriginalFilename());
        String storedFileName = fileStorageService.storeFile(file, documentId);
        document.setStoredFileName(storedFileName);
        document.setContentType(file.getContentType());
        document.setFileSize(file.getSize());
        document.setUploadedAt(java.time.LocalDateTime.now());



        documentRepository.save(document); 
        
        return "File uploaded successfully"; // if not then return success

        // store the file in the storage service

    }

}
