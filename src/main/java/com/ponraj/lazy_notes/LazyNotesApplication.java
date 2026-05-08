package com.ponraj.lazy_notes;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LazyNotesApplication {
    public static void main(String[] args) {
        SpringApplication.run(LazyNotesApplication.class, args);
    }

}
