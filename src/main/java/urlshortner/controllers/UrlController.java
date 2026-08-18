package urlshortner.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import urlshortner.dto.UrlDto;
import urlshortner.services.AuthenticatedUser;
import urlshortner.services.UrlService;

import java.net.URI;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class UrlController {

    private final UrlService urlService;

    @Value("${app.base-url}")
    private String baseUrl;

    @PostMapping("/api/v1/urls")
    public ResponseEntity<UrlDto.ShortenResponse> createShortUrl(
            @Valid @RequestBody UrlDto.ShortenRequest request,
            @AuthenticationPrincipal AuthenticatedUser currentUser) {

        String hash = urlService.shortenUrl(request.originalUrl(), currentUser.id());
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

    @GetMapping("/api/v1/urls/mine")
    public ResponseEntity<List<UrlDto.UrlSummary>> getMyUrls(
            @AuthenticationPrincipal AuthenticatedUser currentUser) {

        List<UrlDto.UrlSummary> summaries = urlService.getUrlsForOwner(currentUser.id()).stream()
                .map(url -> new UrlDto.UrlSummary(
                        url.getId(),
                        baseUrl + "/" + url.getShortHash(),
                        url.getOriginalUrl(),
                        url.getCreatedAt().toString()
                ))
                .toList();

        return ResponseEntity.ok(summaries);
    }
}