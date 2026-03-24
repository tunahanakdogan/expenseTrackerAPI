package com.expense.app.controller;

import com.expense.app.service.PdfExtractionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/v1/files")
@RequiredArgsConstructor
public class FileController {
    private final PdfExtractionService pdfExtractionService;
    @PostMapping("/upload")
    public ResponseEntity<String> uploadPdf(@RequestParam("file")MultipartFile file) {
        if (file.isEmpty() || !file.getContentType().equalsIgnoreCase("application/pdf")) {
            return ResponseEntity.badRequest().body("Dosya yüklenmedi: Dosya boş.");
        }
        try{
            String extractedText = pdfExtractionService.extractTextFromPdf(file);
            return ResponseEntity.ok(extractedText);
        }catch (Exception e){
            return ResponseEntity.internalServerError().body("Dosya işlenirken hata:" + e.getMessage());
        }
    }
}
