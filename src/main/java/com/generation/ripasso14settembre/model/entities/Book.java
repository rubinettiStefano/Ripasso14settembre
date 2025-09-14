package com.generation.ripasso14settembre.model.entities;

import jakarta.persistence.*;
import lombok.Data;

//Spring data jpa, io voglio fare CRUD
//di questi oggetti
//crea in automatico una TABELLA NEL DB che si occupi
//di Book
@Entity
@Data
public class Book
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private int year;

    @ManyToOne(fetch = FetchType.EAGER)
    private Author autore;
}
