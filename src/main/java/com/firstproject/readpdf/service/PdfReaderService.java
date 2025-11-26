package com.firstproject.readpdf.service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class PdfReaderService {
	
	String folderName = "C:\\content\\";

    public File convertPdfToTxt(String filename) throws IOException {
    	 String filePath = folderName + filename;

         File pdfFile = new File(filePath);
         File txtFile = new File("output.txt");

         // Load PDF
         PDDocument document = PDDocument.load(pdfFile);

         // Extract text
         PDFTextStripper stripper = new PDFTextStripper();
         String text = stripper.getText(document);
         document.close();

         try (FileWriter writer = new FileWriter(txtFile)) {
             writer.write(text);
         }

         return txtFile;

}
    
    public String extractPageToTextFile(String pageNumber, String filename) {
    	
    	String pdfPath = folderName + filename;
        try (PDDocument document = PDDocument.load(new File(pdfPath))) {
            int totalPages = document.getNumberOfPages();
int pageNo = Integer.parseInt(pageNumber);
            // Validate page number
            if (pageNo < 1 || pageNo > totalPages) {
                return "Invalid page number. Total pages: " + totalPages;
            }

            PDFTextStripper stripper = new PDFTextStripper();

            // PDFBox is 1-indexed logically, but internally uses 0-index.
            stripper.setStartPage(pageNo);
            stripper.setEndPage(pageNo);

            String text = stripper.getText(document);

            String outputPath = folderName + "outputpage.txt";
			// Write to output.txt
            Files.write(Paths.get(outputPath ), text.getBytes());

            return "Page " + pageNumber + " extracted successfully to " + outputPath;

        } catch (IOException e) {
            e.printStackTrace();
            return "Error: " + e.getMessage();
        }
    }
    
    public ResponseEntity downloadTextFile(File txtFile) {
    	byte[] fileBytes = null;
		try {
			fileBytes = java.nio.file.Files.readAllBytes(txtFile.toPath());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.TEXT_PLAIN);
        headers.set(HttpHeaders.CONTENT_DISPOSITION,
                "attachment; filename=\"" + txtFile.getName() + "\"");
        
        return new ResponseEntity<>(fileBytes, headers, HttpStatus.OK);
        }
}