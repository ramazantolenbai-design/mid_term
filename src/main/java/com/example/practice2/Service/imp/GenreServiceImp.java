package com.example.practice2.Service.imp;

import com.example.practice2.Book.Genres;
import com.example.practice2.Repository.GenreRepository;
import com.example.practice2.Service.GenreService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class GenreServiceImp implements GenreService {
    private final GenreRepository genreRepository;

    public GenreServiceImp(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    @Override
    public List<Genres> getAll() {
        return genreRepository.findAll();
    }

    @Override
    public Genres getById(Long id) {
        return genreRepository.findById(id).orElse(null);
    }

    @Override
    public void addGenre(Genres genres) {
        genreRepository.save(genres);
    }

    @Override
    public void updateGenres(Long id, Genres genres) {
        Genres updategenre = getById(id);
        updategenre.setName(genres.getName());
        genreRepository.save(updategenre);
    }

    @Override
    public boolean DeleteGenres(Long id) {
        Genres genres = getById(id);
        if (Objects.isNull(genres)) {
            return false;
        }
        genreRepository.delete(genres);
        return true;
    }
}
