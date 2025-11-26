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
    		  return pdfReaderService.downloadTextFile(txtFile);
            

         } catch (IOException e) {
        	 return ResponseEntity.status(HttpStatus.NOT_FOUND)
                     .body(null);
         }
     } 
    @GetMapping("/pdf/{filename}/{pageNo}")
    public String getPdf(@PathVariable String filename,@PathVariable String pageNo) throws IOException {
    	 return pdfReaderService.extractPageToTextFile(pageNo,filename);
     } 
    }
    
   

