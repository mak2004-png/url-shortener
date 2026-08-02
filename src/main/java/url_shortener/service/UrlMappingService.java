package url_shortener.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import url_shortener.model.UrlMapping;
import url_shortener.repository.UrlMappingRepository;

import java.util.Optional;
import java.util.UUID;

@Service
public class UrlMappingService {
    @Autowired
    private UrlMappingRepository urlMappingRepository;

    public UrlMapping generateShortUrl(String originalUrl){
        UrlMapping urlMapping = new UrlMapping();
        String shortCode= UUID.randomUUID().toString().substring(0, 8);
        urlMapping.setOriginalUrl(originalUrl);
        urlMapping.setShortUrl(shortCode);
        return urlMappingRepository.save(urlMapping);
    }
    public Optional<UrlMapping> searchOriginalUrl(String shortUrl){

       return urlMappingRepository.findByShortUrl(shortUrl);
    }
}
