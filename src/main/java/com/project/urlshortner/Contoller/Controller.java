package com.project.urlshortner.Contoller;

import com.project.urlshortner.Entity.Url;
import com.project.urlshortner.Service.UrlService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class Controller {


        @Autowired
        private UrlService service;

    @PostMapping("/shorten")
    public String shorten(@RequestParam String originalUrl,
                          @RequestParam(required = false) String customCode) {

        Url url = service.createShortUrl(originalUrl, customCode);

        return "http://localhost:8081/" + url.getShortCode();
    }



        @GetMapping("/{code}")
        public ResponseEntity<?> redirect(@PathVariable String code) {

            String originalUrl = service.getOriginalUrl(code);

            return ResponseEntity.status(302)
                    .location(URI.create(originalUrl))
                    .build();
        }
    }

