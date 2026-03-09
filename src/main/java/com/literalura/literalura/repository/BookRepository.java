package com.literalura.literalura.repository;

import com.literalura.literalura.models.Book;
import com.literalura.literalura.models.LanguageType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("SELECT b FROM Book b WHERE b.language = :language")
    List<Book> findByLanguage(LanguageType language);

    Optional<Book> findByTitle(String title);
}