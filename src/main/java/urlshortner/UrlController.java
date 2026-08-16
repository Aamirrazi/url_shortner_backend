package urlshortner;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequiredArgsConstructor
public class UrlController {

    private final UrlService urlService;

    @Value("${app.base-url}")
    private String baseUrl;

    @PostMapping("/api/v1/urls")
    public ResponseEntity<UrlDto.ShortenResponse> createShortUrl(
            @Valid @RequestBody UrlDto.ShortenRequest request) {

        String hash = urlService.shortenUrl(request.originalUrl());
        String fullShortUrl = baseUrl + "/" + hash;

        return ResponseEntity.ok(new UrlDto.ShortenResponse(fullShortUrl));
    }

    @GetMapping("/{shortHash}")
    public ResponseEntity<Void> redirectToOriginal(@PathVariable String shortHash) {
        String originalUrl = urlService.getOriginalUrl(shortHash);

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(originalUrl))
                .build();
    }
}