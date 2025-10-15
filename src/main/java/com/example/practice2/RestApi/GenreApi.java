package com.example.practice2.RestApi;

import com.example.practice2.Book.Genres;
import com.example.practice2.Service.GenreService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class GenreApi {
    private final GenreService genreService;

    public GenreApi(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping("/genre")
    public ResponseEntity<?> getGenre() {
        return new ResponseEntity<>(genreService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/genre/{id}")
    public ResponseEntity<?> getGenreById(@PathVariable Long id) {
        return new ResponseEntity<>(genreService.getById(id), HttpStatus.OK);
    }

    @PostMapping("/genre/add")
    public ResponseEntity<?> addGenre(@RequestBody Genres genres) {
        genreService.addGenre(genres);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping("/genre/{id}")
    public ResponseEntity<?> updateGenre(@PathVariable Long id, @RequestBody Genres genres) {
        genreService.updateGenres(id, genres);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/genre/{id}")
    public ResponseEntity<?> deleteGenre(@PathVariable Long id) {
        if (genreService.DeleteGenres(id)) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
