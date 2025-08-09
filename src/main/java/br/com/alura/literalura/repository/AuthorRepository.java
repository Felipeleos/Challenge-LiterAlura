package br.com.alura.literalura.repository;

import br.com.alura.literalura.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    Author findByName(String name);

    @Query("select a from Author a where (a.birthYear is null or a.birthYear <= :year) and (a.deathYear is null or a.deathYear >= :year)")
    List<Author> findAliveInYear(@Param("year") Integer year);
}
