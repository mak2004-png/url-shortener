package url_shortener.dto;

public class CreateUrlDto {
    private String originalUrl;

    public CreateUrlDto(){}

    public void setOriginalUrl(String originalUrl) {
        this.originalUrl = originalUrl;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }
}
