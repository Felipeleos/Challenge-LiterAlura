package br.com.alura.literalura.service;

import br.com.alura.literalura.client.GutendexClient;
import br.com.alura.literalura.client.GutendexDto;
import br.com.alura.literalura.model.Author;
import br.com.alura.literalura.model.Book;
import br.com.alura.literalura.repository.AuthorRepository;
import br.com.alura.literalura.repository.BookRepository;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class BookService {
    private final GutendexClient client = new GutendexClient();
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public BookService(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @Transactional
    public Optional<Book> searchAndSaveByTitle(String title) {
        try {
            Optional<GutendexDto.BookDto> dtoOpt = client.searchFirstByTitle(title);
            if (dtoOpt.isEmpty()) return Optional.empty();
            GutendexDto.BookDto dto = dtoOpt.get();
            Long gid = dto.getId();
            if (bookRepository.existsById(gid)) {
                return bookRepository.findById(gid);
            }
            String lang = dto.getLanguages()!=null && !dto.getLanguages().isEmpty() ? dto.getLanguages().get(0) : "-";
            Integer downloads = dto.getDownload_count()!=null ? dto.getDownload_count() : 0;
            Author author = null;
            if (dto.getAuthors()!=null && !dto.getAuthors().isEmpty()) {
                Map<String,Object> a = dto.getAuthors().get(0);
                String name = a.getOrDefault("name", "").toString();
                Integer birth = a.get("birth_year")!=null ? ((Number)a.get("birth_year")).intValue() : null;
                Integer death = a.get("death_year")!=null ? ((Number)a.get("death_year")).intValue() : null;
                author = authorRepository.findByName(name);
                if (author==null) {
                    author = new Author(name, birth, death);
                }
            }
            Book book = new Book(gid, dto.getTitle(), lang, downloads, author);
            Book saved = bookRepository.save(book);
            return Optional.of(saved);
        } catch (Exception e) {
            return Optional.empty();
        }
    }

    public List<Book> listBooks() { return bookRepository.findAll(); }
    public List<Author> listAuthors() { return authorRepository.findAll(); }
    public List<Author> authorsAliveInYear(Integer year) { return authorRepository.findAliveInYear(year); }
    public List<Book> booksByLanguage(String lang) { return bookRepository.findByLanguageIgnoreCase(lang); }
}
