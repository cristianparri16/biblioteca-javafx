
package com.mycompany.biblioteca.modelo;

import java.util.Set;
import java.util.TreeSet;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/** Catálogo de la biblioteca. Los datos solo existen en memoria. */
public class Biblioteca {

    private final ObservableList<Libro> libros = FXCollections.observableArrayList();

    /** @return la lista observable de libros: avisa cuando se añade o se quita uno */
    public ObservableList<Libro> getLibros() {
        return libros;
    }

    /** @return false si es null o ya existe un libro con el mismo título y autor */
    public boolean agregar(Libro libro) {
        if (libro == null || existe(libro.getTitulo(), libro.getAutor())) {
            return false;
        }
        return libros.add(libro);
    }

    /** @return true si hay un libro con ese título y autor (sin distinguir mayúsculas) */
    public boolean existe(String titulo, String autor) {
        return libros.stream().anyMatch(l ->
                l.getTitulo().equalsIgnoreCase(titulo.trim())
                && l.getAutor().equalsIgnoreCase(autor.trim()));
    }

    public boolean eliminar(Libro libro) {
        return libros.remove(libro);
    }

    /** @return géneros sin repetir, en orden alfabético */
    public Set<String> generos() {
        Set<String> generos = new TreeSet<>();
        for (Libro libro : libros) {
            generos.add(libro.getGenero());
        }
        return generos;
    }

 

    public static Biblioteca conDatosDeEjemplo() {
        Biblioteca b = new Biblioteca();
        b.agregar(new Libro("La isla del tesoro", "Robert Louis Stevenson", 1883, 292, "aventuras", true));
        b.agregar(new Libro("La vuelta al mundo en ochenta días", "Julio Verne", 1873, 288, "aventuras", false));
        b.agregar(new Libro("Robinson Crusoe", "Daniel Defoe", 1719, 320, "aventuras", true));
        b.agregar(new Libro("Las aventuras de Tom Sawyer", "Mark Twain", 1876, 274, "aventuras", false));

        b.agregar(new Libro("El Señor de los Anillos", "J. R. R. Tolkien", 1954, 1216, "fantasía", true));
        b.agregar(new Libro("El Hobbit", "J. R. R. Tolkien", 1937, 310, "fantasía", false));
        b.agregar(new Libro("Harry Potter y la piedra filosofal", "J. K. Rowling", 1997, 256, "fantasía", true));
        b.agregar(new Libro("Las crónicas de Narnia", "C. S. Lewis", 1950, 208, "fantasía", true));

        b.agregar(new Libro("Viaje al centro de la Tierra", "Julio Verne", 1864, 340, "ciencia ficción", true));
        b.agregar(new Libro("Veinte mil leguas de viaje submarino", "Julio Verne", 1870, 420, "ciencia ficción", false));
        b.agregar(new Libro("Dune", "Frank Herbert", 1965, 688, "ciencia ficción", true));
        b.agregar(new Libro("1984", "George Orwell", 1949, 326, "ciencia ficción", true));
        return b;
    }
    }

