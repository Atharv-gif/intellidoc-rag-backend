package com.atharv.documentrag.service;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;



@Service
public class FileStorageService {

    String storeFileName;


    public Path getFilePath(String storedFileName){
        return Paths.get("uploads", storedFileName);
    }

    public String storeFile(MultipartFile file, String documentId) throws IOException {

        Path path = Paths.get("uploads"); // represents the folder 
        Files.createDirectories(path);// makes the folder if it does not exist

        String originalFileName = file.getOriginalFilename(); // gets the original file name
        int index = originalFileName.lastIndexOf('.');
        String extension = originalFileName.substring(index); // gets the extension of the file

        if(extension.equals(".pdf") || extension.equals(".txt") || extension.equals(".docx")){  
            storeFileName = documentId + extension;
        } else {
            throw new RuntimeException("Invalid file type"); // throws an exception if the file is not of the correct type
        }

        path = path.resolve(storeFileName); // stores the file in the path with the new name


        System.out.println(path.toAbsolutePath());

        Files.copy(file.getInputStream(), path); // transfer files to the path
        
        return storeFileName;



    }

    

}
