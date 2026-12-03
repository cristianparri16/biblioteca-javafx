package com.mycompany.biblioteca.controlador;

import com.mycompany.biblioteca.modelo.Biblioteca;
import com.mycompany.biblioteca.modelo.Libro;
import com.mycompany.biblioteca.vista.VistaNuevoLIbro;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

/**
 * Controlador de la ventana para crear un libro nuevo.
 */
public class ControladorNuevoLibro {

    private final Biblioteca modelo;
    private final VistaNuevoLIbro vista;
    private final Stage ventana;

    /**
     * Prepara el controlador y enlaza los eventos de los botones.
     *
     * @param modelo catalogo de libros
     * @param vista vista del formulario
     * @param ventana ventana del formulario
     */
    public ControladorNuevoLibro(Biblioteca modelo, VistaNuevoLIbro vista, Stage ventana) {
        this.modelo = modelo;
        this.vista = vista;
        this.ventana = ventana;

        vista.rellenarGeneros(modelo.generos());
        ponerEventos();
    }

    /**
     * Asigna las acciones a los botones de cancelar y guardar.
     */
    public void ponerEventos() {
        vista.getBtnCancelar().setOnAction(e -> ventana.close());
        vista.getBtnGuardar().setOnAction(e -> guardar());
    }

    /**
     * Muestra una ventana de aviso cuando no se puede guardar el libro.
     *
     * @param mensaje texto explicativo del aviso
     */
    public void mostrarAviso(String mensaje) {
        Alert aviso = new Alert(Alert.AlertType.WARNING);
        aviso.setTitle("Nuevo libro");
        aviso.setHeaderText("No se puede guardar el libro");
        aviso.setContentText(mensaje);
        aviso.showAndWait();
    }

    /**
     * Comprueba los datos del formulario y guarda el libro si es valido.
     */
    public void guardar() {
        String titulo = vista.getTxtTitulo().getText().trim();
        String autor = vista.getTxtAutor().getText().trim();
        String genero = vista.getCbGenero().getEditor().getText().trim();
        if (genero.isEmpty() && vista.getCbGenero().getValue() != null) {
            genero = vista.getCbGenero().getValue().trim();
        }

        if (titulo.isBlank()) {
            mostrarAviso("Falta el titulo. Escribelo para poder guardar.");
            return;
        }

        if (autor.isBlank()) {
            mostrarAviso("Falta el autor. Escribelo para poder guardar.");
            return;
        }

        if (genero.isBlank()) {
            mostrarAviso("Falta el genero. Escribelo o elige uno.");
            return;
        }

        int año = vista.getSpAño().getValue();
        int paginas = vista.getSpPaginas().getValue();

        if (modelo.existe(titulo, autor)) {
            mostrarAviso("Ya existe un libro con ese titulo y autor.");
            return;
        }

        Libro nuevo = new Libro(titulo, autor, año, paginas, genero.toLowerCase(), true);

        if (modelo.agregar(nuevo)) {
            ventana.close();
        } else {
            mostrarAviso("No se pudo anadir el libro.");
        }
    }
}