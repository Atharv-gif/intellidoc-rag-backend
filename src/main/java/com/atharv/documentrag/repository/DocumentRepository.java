package com.atharv.documentrag.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.atharv.documentrag.entity.Document;

@Repository
public interface DocumentRepository extends JpaRepository<Document, Long> {
    Document findByDocumentId(String documentId);

    Document findByStoredFileName(String storedFileName);
}
