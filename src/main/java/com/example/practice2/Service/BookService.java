package com.example.practice2.Service;

import com.example.practice2.Dto.BookDto;

import java.util.List;

public interface BookService {
    List<BookDto> getAll();

    BookDto getById(Long id);

    BookDto addBook(BookDto bookDto);

    BookDto updateBook(Long id, BookDto bookDto);

    boolean deleteBook(Long id);
}
