package com.generation.ripasso14settembre.model.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Author {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name, surname;

    @OneToMany(mappedBy = "autore", fetch = FetchType.EAGER)
    private List<Book> books;
}
