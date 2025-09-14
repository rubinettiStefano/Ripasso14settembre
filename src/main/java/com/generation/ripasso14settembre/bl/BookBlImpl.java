package com.generation.ripasso14settembre.bl;

import com.generation.ripasso14settembre.model.entities.Book;
import com.generation.ripasso14settembre.model.repositories.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BookBlImpl implements BookBl
{


    @Autowired
    BookRepository repo;

    @Override
    public void printAllBooks()
    {
       for(Book b : repo.findAll())
           System.out.println(b.getTitle());
    }

    @Override
    public void printOneBook(Long id)
    {
        System.out.println("FAI FINTA CHE ABBIA STAMPATO UN LIBRO");

    }
}
