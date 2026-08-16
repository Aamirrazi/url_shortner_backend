package urlshortner;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import urlshortner.models.Url;

import java.security.SecureRandom;

@Service
@RequiredArgsConstructor
public class UrlService {

    private final UrlRepository urlRepository;

    private static final String BASE62_CHARS = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final int HASH_LENGTH = 6;
    private final SecureRandom random = new SecureRandom();

    public String shortenUrl(String originalUrl) {
        String hash;
        // Generate a hash and ensure it doesn't already exist (collision handling)
        do {
            hash = generateHash();
        } while (urlRepository.findByShortHash(hash).isPresent());

        Url url = new Url();
        url.setOriginalUrl(originalUrl);
        url.setShortHash(hash);
        urlRepository.save(url);

        return hash;
    }

    public String getOriginalUrl(String shortHash) {
        return urlRepository.findByShortHash(shortHash)
                .map(Url::getOriginalUrl)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "URL not found"));
    }

    private String generateHash() {
        StringBuilder sb = new StringBuilder(HASH_LENGTH);
        for (int i = 0; i < HASH_LENGTH; i++) {
            sb.append(BASE62_CHARS.charAt(random.nextInt(BASE62_CHARS.length())));
        }
        return sb.toString();
    }
}