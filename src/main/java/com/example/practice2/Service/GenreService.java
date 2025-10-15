package com.example.practice2.Service;

import com.example.practice2.Book.Genres;

import java.util.List;

public interface GenreService {
    List<Genres> getAll();

    Genres getById(Long id);

    void addGenre(Genres genres);

    void updateGenres(Long id, Genres genres);

    boolean DeleteGenres(Long id);
}
