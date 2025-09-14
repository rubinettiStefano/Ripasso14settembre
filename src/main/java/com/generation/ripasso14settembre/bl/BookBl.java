package com.generation.ripasso14settembre.bl;

public interface BookBl
{
    /**
     * Stampa in console tutti i libri presenti nel db
     */
    void printAllBooks();

    /**
     * Stampa in console un singolo libro di cui passiamo
     * ID come parametro.
     * Se non esiste stampa "LIBRO NON TROVATO"
     */
    void printOneBook(Long id);
}
