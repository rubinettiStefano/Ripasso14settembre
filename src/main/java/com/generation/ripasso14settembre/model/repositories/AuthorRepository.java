package com.generation.ripasso14settembre.model.repositories;

import com.generation.ripasso14settembre.model.entities.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author,Long> {
}
