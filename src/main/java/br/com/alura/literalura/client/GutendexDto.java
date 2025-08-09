package br.com.alura.literalura.client;

import java.util.List;
import java.util.Map;

public class GutendexDto {
    private Integer count;
    private String next;
    private String previous;
    private List<BookDto> results;

    public static class BookDto {
        private Long id;
        private String title;
        private List<Map<String,Object>> authors;
        private List<String> languages;
        private Integer download_count;

        public Long getId() { return id; }
        public String getTitle() { return title; }
        public List<Map<String,Object>> getAuthors() { return authors; }
        public List<String> getLanguages() { return languages; }
        public Integer getDownload_count() { return download_count; }
    }

    public Integer getCount() { return count; }
    public java.util.List<BookDto> getResults() { return results; }
}
