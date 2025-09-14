package com.generation.ripasso14settembre.model.repositories;

import com.generation.ripasso14settembre.model.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book,Long>
{
}
