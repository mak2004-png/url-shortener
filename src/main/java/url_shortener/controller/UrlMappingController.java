package url_shortener.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import url_shortener.dto.CreateUrlDto;
import url_shortener.model.UrlMapping;
import url_shortener.service.UrlMappingService;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/api/urls")

public class UrlMappingController {
    @Autowired
    private UrlMappingService urlMappingService;

    @PostMapping
    public ResponseEntity<UrlMapping> createShortUrl(@RequestBody CreateUrlDto createUrlDto)
    {
        UrlMapping urlMapping = urlMappingService.generateShortUrl(createUrlDto.getOriginalUrl());
        return ResponseEntity.status(HttpStatus.CREATED).body(urlMapping);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<UrlMapping> redirect(@PathVariable String shortCode){
        Optional<UrlMapping> result = urlMappingService.searchOriginalUrl(shortCode);
        if (result.isPresent()){
            UrlMapping urlMapping = result.get();
            return ResponseEntity.status(HttpStatus.FOUND)
                    .location(URI.create(urlMapping.getOriginalUrl()))
                    .build();
        }
        else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

    }

}
