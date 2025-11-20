package com.firstproject.readpdf.service;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;

@Service
public class PdfReaderService {

    public File convertPdfToTxt(String filename) throws IOException {
    	 String filePath = "C:\\content\\" + filename;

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
}