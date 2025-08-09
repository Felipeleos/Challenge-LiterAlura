package br.com.alura.literalura.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Optional;

public class GutendexClient {
    private final String baseUrl;
    private final HttpClient http = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(10)).build();
    private final Gson gson = new GsonBuilder().create();

    public GutendexClient() {
        this.baseUrl = "https://gutendex.com";
    }

    public Optional<GutendexDto.BookDto> searchFirstByTitle(String title) throws IOException, InterruptedException {
        String q = URLEncoder.encode(title, StandardCharsets.UTF_8);
        String uri = String.format("%s/books?search=%s", baseUrl, q);
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(uri))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();
        HttpResponse<String> resp = http.send(req, HttpResponse.BodyHandlers.ofString());
        if (resp.statusCode() >=200 && resp.statusCode()<300) {
            GutendexDto dto = gson.fromJson(resp.body(), GutendexDto.class);
            if (dto.getResults()!=null && !dto.getResults().isEmpty()) {
                return Optional.of(dto.getResults().get(0));
            }
        }
        return Optional.empty();
    }
}
