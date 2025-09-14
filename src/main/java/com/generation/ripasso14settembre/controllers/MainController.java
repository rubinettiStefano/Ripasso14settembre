package com.generation.ripasso14settembre.controllers;

import com.generation.ripasso14settembre.bl.BookBl;
import com.generation.ripasso14settembre.bl.BookBlImpl;
import com.generation.ripasso14settembre.model.entities.Author;
import com.generation.ripasso14settembre.model.entities.Book;
import com.generation.ripasso14settembre.model.repositories.AuthorRepository;
import com.generation.ripasso14settembre.model.repositories.BookRepository;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class MainController
{

    @Autowired
    BookRepository repo;

    @Autowired
    AuthorRepository aRepo;


    @GetMapping("stampaorwell")
    public String stampaOrwell(Model m) {
        Author a = aRepo.findById(1L).get();
        m.addAttribute("orw",a);
        return "orwpage";
    }

    @GetMapping("stampatutti")
    public String stampaAll(Model m)
    {
        List<Book> bookList = repo.findAll();
        Map<String, Integer> numberMap = Map.of(
                "due", 2,
                "tre", 3,
                "sette", 7
        );

        // Mappa finale: chiave String, valore List<Integer> con la tabellina fino a 9
        Map<String, List<Integer>> tables = new HashMap<>();

        for (Map.Entry<String, Integer> entry : numberMap.entrySet()) {
            String key = entry.getKey();
            int value = entry.getValue();
            List<Integer> table = new ArrayList<>();

            // Costruisce la tabellina dal 1 al 9
            for (int i = 1; i <= 9; i++) {
                table.add(value * i);
            }

            tables.put(key, table);
        }

        m.addAttribute("titoloStampa","Tutti i libri nel sistema");
        m.addAttribute("books",bookList);
        m.addAttribute("tabelline",tables);

        return "libri";
    }
}
