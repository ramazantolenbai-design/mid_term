package com.example.practice2.Service.imp;

import com.example.practice2.Book.Book;
import com.example.practice2.Dto.BookDto;
import com.example.practice2.Mapper.BookMapper;
import com.example.practice2.Repository.BookRepository;
import com.example.practice2.Service.BookService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class BookServiceImp implements BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    @Override
    public List<BookDto> getAll() {
        return bookMapper.toDtoList(bookRepository.findAll());
    }

    @Override
    public BookDto getById(Long id) {
        return bookMapper.toDto(bookRepository.findById(id).orElse(null));
    }

    @Override
    public BookDto addBook(BookDto bookDto) {
        Book book = bookMapper.toBook(bookDto);
        Book savedBook = bookRepository.save(book);
        return bookMapper.toDto(savedBook);
    }

    @Override
    public BookDto updateBook(Long id, BookDto bookDto) {
        Book updateBook = bookRepository.findById(id).orElseThrow();

        updateBook.setTitle(bookDto.getTitle());
        updateBook.setAuthor(bookDto.getAuthor());
        updateBook.setPrice(bookDto.getPrice());
        updateBook.setDescription(bookDto.getDescription());

        Book savedBook = bookRepository.save(updateBook);
        return bookMapper.toDto(savedBook);
    }

    @Override
    public boolean deleteBook(Long id) {
        Book book = bookRepository.findById(id).orElse(null);
        if (book == null) {
            return false;
        }
        bookRepository.delete(book);
        return true;
    }
}
