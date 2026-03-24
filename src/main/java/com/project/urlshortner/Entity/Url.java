package com.project.urlshortner.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Url {

        @Id
        @GeneratedValue
        private Long id;

        private String originalUrl;
        private String shortCode;

        private int clickCount = 0;
        private LocalDateTime createdAt;
        private LocalDateTime expiryDate;
}



