package com.atharv.documentrag.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDateTime;

@Entity
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String documentId;

    public String getDocumentId(){
        return documentId;
    }

    public void setDocumentId(String documentId){
        this.documentId = documentId;
    }


    private String originalFileName;

    public String getOriginalFileName(){
        return originalFileName;
    }

    public void setOriginalFileName(String originalFileName){
        this.originalFileName = originalFileName;
    }

    private String storedFileName;

    public String getStoredFileName(){
        return storedFileName;
    }

    public void setStoredFileName(String storedFileName){
        this.storedFileName = storedFileName;
    }

    private String contentType; 

    public String getContentType(){
        return contentType;
    }

    public void setContentType(String contentType){
        this.contentType = contentType;
    }


    private Long fileSize;

    public Long getFileSize(){
        return fileSize;
    }

    public void setFileSize(Long fileSize){
        this.fileSize = fileSize;
    }


    private LocalDateTime uploadedAt;
    
    public LocalDateTime getUploadedAt(){
        return uploadedAt;
    }

    public void setUploadedAt(LocalDateTime uploadedAt){
        this.uploadedAt = uploadedAt;
    }

    public void setId(String documentId2) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setId'");
    }
    
    
}
