package com.example.practice2.Dto;

import lombok.*;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BookDto {
    private Long id;

    private String title;
    private String author;
    private long price;
    private String description;
}
