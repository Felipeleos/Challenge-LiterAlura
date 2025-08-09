package br.com.alura.literalura;

import br.com.alura.literalura.model.Book;
import br.com.alura.literalura.model.Author;
import br.com.alura.literalura.service.BookService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@SpringBootApplication
public class LiteraluraApplication {

    public static void main(String[] args) {
        SpringApplication.run(LiteraluraApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(BookService bookService) {
        return args -> {
            Scanner sc = new Scanner(System.in);
            while (true) {
                System.out.println("\n=== LiterAlura - Menu ===");
                System.out.println("1) Buscar livro pelo título (consulta Gutendex e salva)"); 
                System.out.println("2) Listar livros registrados"); 
                System.out.println("3) Listar autores"); 
                System.out.println("4) Listar autores vivos em um ano"); 
                System.out.println("5) Listar livros por idioma"); 
                System.out.println("0) Sair");
                System.out.print("Escolha: ");
                String opt = sc.nextLine().trim();
                if (opt.equals("0")) break;
                switch (opt) {
                    case "1": {
                        System.out.print("Título para buscar: ");
                        String title = sc.nextLine().trim();
                        Optional<Book> b = bookService.searchAndSaveByTitle(title);
                        if (b.isPresent()) {
                            System.out.println("Salvo: " + b.get());
                        } else {
                            System.out.println("Livro não encontrado ou erro na API."); 
                        }
                        break;
                    }
                    case "2": {
                        List<Book> books = bookService.listBooks();
                        if (books.isEmpty()) System.out.println("Nenhum livro registrado.");
                        books.forEach(System.out::println);
                        break;
                    }
                    case "3": {
                        List<Author> authors = bookService.listAuthors();
                        if (authors.isEmpty()) System.out.println("Nenhum autor registrado.");
                        authors.forEach(System.out::println);
                        break;
                    }
                    case "4": {
                        System.out.print("Ano (ex: 1800): ");
                        String y = sc.nextLine().trim();
                        try {
                            Integer year = Integer.parseInt(y);
                            List<Author> alive = bookService.authorsAliveInYear(year);
                            if (alive.isEmpty()) System.out.println("Nenhum autor vivo nesse ano."); 
                            alive.forEach(System.out::println);
                        } catch (NumberFormatException nfe) {
                            System.out.println("Ano inválido.");
                        }
                        break;
                    }
                    case "5": {
                        System.out.print("Idioma (ex: en, pt, es, fr): ");
                        String lang = sc.nextLine().trim();
                        List<Book> byLang = bookService.booksByLanguage(lang);
                        if (byLang.isEmpty()) System.out.println("Nenhum livro nesse idioma."); 
                        byLang.forEach(System.out::println);
                        break;
                    }
                    default:
                        System.out.println("Opção inválida.");
                }
            }
            System.out.println("Encerrando LiterAlura."); 
        };
    }
}
