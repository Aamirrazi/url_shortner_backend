//package urlshortner;
//
//public class UrlDto {
//    public record ShortenRequest(String originalUrl) {}
//    public record ShortenResponse(String shortUrl) {}
//}

package urlshortner;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public class UrlDto {

    public record ShortenRequest(
            @NotBlank(message = "originalUrl is required")
            @URL(message = "originalUrl must be a valid URL")
            String originalUrl
    ) {}

    public record ShortenResponse(String shortUrl) {}
}