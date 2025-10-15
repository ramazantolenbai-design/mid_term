package com.example.practice2.Repository;

import com.example.practice2.Book.Genres;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GenreRepository extends JpaRepository<Genres, Long> {

}
