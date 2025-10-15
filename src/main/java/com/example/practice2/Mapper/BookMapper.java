package com.example.practice2.Mapper;

import com.example.practice2.Book.Book;
import com.example.practice2.Dto.BookDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookMapper {
    @Mapping(target = "title",source = "titleEntity")
    @Mapping(target = "author",source = "authorEntity")
    @Mapping(target = "price",source = "priceEntity")
    @Mapping(target = "description",source = "descriptionEntity")
    BookDto toDto(Book book);
    @Mapping(target = "titleEntity",source = "title")
    @Mapping(target = "authorEntity",source = "author")
    @Mapping(target = "priceEntity",source = "price")
    @Mapping(target = "descriptionEntity",source = "description")
    Book toBook(BookDto bookDto);
    List<BookDto> toDtoList(List<Book> bookList);
}
