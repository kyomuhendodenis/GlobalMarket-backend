package com.globalmarket.backend.controller;


import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;



@RestController
@RequestMapping("/api/files")
@CrossOrigin(origins = "http://localhost:3000")
public class FileController {


    private final String uploadPath =
            "src/main/resources/uploads/";


    @PostMapping("/upload")
    public String upload(
            @RequestParam("file") MultipartFile file
    ) throws IOException {


        Path path = Paths.get(uploadPath);


        if(!Files.exists(path)){
            Files.createDirectories(path);
        }


        String fileName =
                System.currentTimeMillis()
                + "_"
                + file.getOriginalFilename();


        Files.copy(
                file.getInputStream(),
                path.resolve(fileName),
                StandardCopyOption.REPLACE_EXISTING
        );


        return fileName;

    }

}