package com.literalura.literalura.repository;

import com.literalura.literalura.models.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Autor,Long> {

    Optional<Autor> findByName(String name);

    @Query("SELECT a FROM Autor a WHERE a.birth_year <= :year AND a.death_year > :year")
    List<Autor> findByYearAlive(int year);
}
