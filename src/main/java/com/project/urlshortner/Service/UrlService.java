package com.project.urlshortner.Service;

import com.project.urlshortner.Entity.Url;
import com.project.urlshortner.Repository.UrlRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;


@Service
public class UrlService {


    @Autowired
    private UrlRepository repository;

    public String generateShortCode() {
        return UUID.randomUUID().toString().substring(0, 6);
    }

//    public Url createShortUrl(String originalUrl) {
//        Url url = new Url();
//        url.setOriginalUrl(originalUrl);
//        url.setShortCode(generateShortCode());
//        return repository.save(url);
//    }


    public Url createShortUrl(String originalUrl, String customCode) {

        String code;

        if (customCode != null && !customCode.isEmpty()) {
            code = customCode;
        } else {
            code = generateShortCode();
        }

        Url url = new Url();
        url.setOriginalUrl(originalUrl);
        url.setShortCode(code);
        url.setCreatedAt(LocalDateTime.now());
        url.setExpiryDate(LocalDateTime.now().plusDays(1)); // expires in 1 day

        return repository.save(url);
    }


    public String getOriginalUrl(String code) {

        Url url = repository.findByShortCode(code)
                .orElseThrow(() -> new RuntimeException("URL not found"));

        // 🔥 Check expiry
        if (url.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Link expired");
        }

        // 🔥 Increase click count
        url.setClickCount(url.getClickCount() + 1);
        repository.save(url);

        return url.getOriginalUrl();
    }
}




