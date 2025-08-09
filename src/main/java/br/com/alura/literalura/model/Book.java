package br.com.alura.literalura.model;

import javax.persistence.*;

@Entity
public class Book {
    @Id
    private Long gutendexId; // using Gutendex id as PK
    private String title;
    private String language;
    private Integer downloadCount;

    @ManyToOne(cascade = CascadeType.PERSIST)
    private Author author;

    public Book() {}

    public Book(Long gutendexId, String title, String language, Integer downloadCount, Author author) {
        this.gutendexId = gutendexId;
        this.title = title;
        this.language = language;
        this.downloadCount = downloadCount;
        this.author = author;
    }

    public Long getGutendexId() { return gutendexId; }
    public String getTitle() { return title; }
    public String getLanguage() { return language; }
    public Integer getDownloadCount() { return downloadCount; }
    public Author getAuthor() { return author; }

    public void setTitle(String title) { this.title = title; }
    public void setLanguage(String language) { this.language = language; }
    public void setDownloadCount(Integer downloadCount) { this.downloadCount = downloadCount; }
    public void setAuthor(Author author) { this.author = author; }

    @Override
    public String toString() {
        return String.format("Book[id=%d, title=%s, lang=%s, downloads=%d, author=%s]", gutendexId, title, language, downloadCount, author!=null?author.getName():"-") ;
    }
}
