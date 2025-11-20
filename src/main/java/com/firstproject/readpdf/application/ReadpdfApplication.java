package com.firstproject.readpdf.application;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.firstproject.readpdf")
public class ReadpdfApplication {

    public static void main(String[] args) {
        SpringApplication.run(ReadpdfApplication.class, args);
    }
}