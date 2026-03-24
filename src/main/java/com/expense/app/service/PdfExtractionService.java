package com.expense.app.service;

import lombok.extern.slf4j.Slf4j;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.apache.pdfbox.Loader;
import java.io.IOException;

@Service
@Slf4j
public class PdfExtractionService {
    public String extractTextFromPdf(MultipartFile file){
        log.info("PDF file is in progress: {}", file.getName());
        try (PDDocument document = Loader.loadPDF(file.getBytes())) {

            PDFTextStripper pdfStripper = new PDFTextStripper();
            String extractedText = pdfStripper.getText(document);

            log.info("PDF başarıyla metne çevrildi. Toplam karakter sayısı: {}", extractedText.length());
            return extractedText;

        } catch (IOException e) {
            log.error("PDF okunurken hata oluştu", e);
            throw new RuntimeException("PDF okuma sırasında bir hata oluştu: " + e.getMessage());
        }
    }
}
