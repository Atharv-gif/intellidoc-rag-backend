package com.atharv.documentrag.service;

import java.io.IOException;
import org.apache.pdfbox.Loader;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;

import java.nio.file.Path;




@Service
public class PdfExtractionService {

    public String extractTextFromPdf(Path filePath) {

        if(!filePath.getFileName().toString().endsWith(".pdf")){
            throw new RuntimeException("Invalid file type");
        }

    try(PDDocument document = Loader.loadPDF(filePath.toFile())) {
        PDFTextStripper pdfStripper = new PDFTextStripper();
        String text = pdfStripper.getText(document);
        return text;
    } catch (IOException e) {
        throw new RuntimeException("Error extracting text from PDF", e);

        
    }
    
}
}
