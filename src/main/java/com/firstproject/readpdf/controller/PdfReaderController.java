package com.firstproject.readpdf.controller;

import java.io.File;
import java.io.IOException;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.firstproject.readpdf.service.PdfReaderService;



@RestController
public class PdfReaderController {

    private final PdfReaderService pdfReaderService;

    public PdfReaderController(PdfReaderService pdfReaderService) {
        this.pdfReaderService = pdfReaderService;
    }

    @GetMapping("/pdf/{filename}")
    public ResponseEntity<byte[]> getPdf(@PathVariable String filename) {
    	 try {
    		  File txtFile = pdfReaderService.convertPdfToTxt(filename);
    		 byte[] fileBytes = java.nio.file.Files.readAllBytes(txtFile.toPath());

             HttpHeaders headers = new HttpHeaders();
             headers.setContentType(MediaType.TEXT_PLAIN);
             headers.set(HttpHeaders.CONTENT_DISPOSITION,
                     "attachment; filename=\"" + txtFile.getName() + "\"");

             return new ResponseEntity<>(fileBytes, headers, HttpStatus.OK);

         } catch (IOException e) {
        	 return ResponseEntity.status(HttpStatus.NOT_FOUND)
                     .body(null);
         }
     } 
    }
    
   

