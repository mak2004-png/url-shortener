package url_shortener.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import url_shortener.model.UrlMapping;

import java.util.Optional;

public interface UrlMappingRepository extends JpaRepository<UrlMapping,Long> {

    Optional<UrlMapping> findByShortUrl(String shortUrl);
}
