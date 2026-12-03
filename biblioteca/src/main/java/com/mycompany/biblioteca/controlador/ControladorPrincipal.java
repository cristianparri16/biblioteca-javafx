package com.mycompany.biblioteca.controlador;

import com.mycompany.biblioteca.modelo.Biblioteca;
import com.mycompany.biblioteca.modelo.Libro;
import com.mycompany.biblioteca.vista.VistaNuevoLIbro;
import com.mycompany.biblioteca.vista.VistaPrincipal;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Controlador principal que une la vista principal con el modelo Biblioteca.
 */
public class ControladorPrincipal {

    private final Biblioteca modelo;
    private final VistaPrincipal vista;
    private final Stage stage;
    private final ObservableList<Libro> librosFiltrados = FXCollections.observableArrayList();

    /**
     * Prepara el controlador, enlaza la lista y registra los eventos.
     *
     * @param modelo catalogo de libros
     * @param vista vista principal de la aplicacion
     * @param stage ventana principal
     */
    public ControladorPrincipal(Biblioteca modelo, VistaPrincipal vista, Stage stage) {
        this.modelo = modelo;
        this.vista = vista;
        this.stage = stage;

        iniciarLista();
        ponerListeners();
        ponerMenu();
        cargarTodo();
    }

    /**
     * Asigna la lista filtrada a la vista y carga los generos.
     */
    public void iniciarLista() {
        vista.getLista().setItems(librosFiltrados);
        vista.actualizarGeneros(modelo.generos());
    }

    /**
     * Registra los cambios en filtros, seleccion de la lista y catalogo.
     */
    public void ponerListeners() {
        vista.getCampoBusqueda().textProperty().addListener((obs, anterior, nuevo) -> filtrar());
        vista.getComboGenero().valueProperty().addListener((obs, anterior, nuevo) -> filtrar());
        vista.getGrupoDisponibilidad().selectedToggleProperty().addListener((obs, anterior, nuevo) -> filtrar());

        vista.getLista().getSelectionModel().selectedItemProperty().addListener((obs, anterior, nuevo) -> {
            vista.mostrarFicha(nuevo);
            actualizarSeleccion();
        });

        // Cuando se anade o se borra un libro del modelo se refresca todo
        modelo.getLibros().addListener((javafx.beans.Observable obs) -> {
            vista.actualizarGeneros(modelo.generos());
            filtrar();
            actualizarSeleccion();
        });
    }

    /**
     * Asigna las acciones a las opciones del menu y al menu contextual.
     */
    public void ponerMenu() {
        vista.getItemNuevoLibro().setOnAction(e -> nuevoLibro());
        vista.getItemSalir().setOnAction(e -> stage.close());
        vista.getItemPrestar().setOnAction(e -> prestar());
        vista.getItemDevolver().setOnAction(e -> devolver());
        vista.getItemEliminar().setOnAction(e -> borrar());
        vista.getItemAcercaDe().setOnAction(e -> acercaDe());
    }

    /**
     * Filtra los libros segun texto, genero y disponibilidad y actualiza el contador.
     */
    public void filtrar() {
        String filtroTexto = vista.getCampoBusqueda().getText().trim().toLowerCase();

        String generoSeleccionado = vista.getComboGenero().getValue();
        boolean filtrarGenero = generoSeleccionado != null && !generoSeleccionado.equals("Todos");

        boolean soloDisponibles = vista.getRadioDisponibles().isSelected();
        boolean soloPrestados = vista.getRadioPrestados().isSelected();

        librosFiltrados.clear();

        for (Libro libro : modelo.getLibros()) {
            if (!filtroTexto.isEmpty()) {
                boolean coincideTitulo = libro.getTitulo().toLowerCase().contains(filtroTexto);
                boolean coincideAutor = libro.getAutor().toLowerCase().contains(filtroTexto);
                if (!coincideTitulo && !coincideAutor) {
                    continue;
                }
            }

            if (filtrarGenero && !libro.getGenero().equalsIgnoreCase(generoSeleccionado)) {
                continue;
            }

            if (soloDisponibles && !libro.isDisponible()) {
                continue;
            }

            if (soloPrestados && libro.isDisponible()) {
                continue;
            }

            librosFiltrados.add(libro);
        }

        contar();
    }

    /**
     * Marca como prestado el libro seleccionado si esta disponible.
     */
    public void prestar() {
        Libro libro = vista.getLista().getSelectionModel().getSelectedItem();
        if (libro == null) {
            return;
        }

        if (libro.prestar()) {
            refrescar(libro, "Prestado: " + libro.getTitulo());
        } else {
            vista.mostrarMensaje("El libro ya esta prestado.");
        }
    }

    /**
     * Marca como disponible el libro seleccionado si estaba prestado.
     */
    public void devolver() {
        Libro libro = vista.getLista().getSelectionModel().getSelectedItem();
        if (libro == null) {
            return;
        }

        if (libro.devolver()) {
            refrescar(libro, "Devuelto: " + libro.getTitulo());
        } else {
            vista.mostrarMensaje("El libro ya esta disponible.");
        }
    }

    /**
     * Elimina del catalogo el libro seleccionado.
     */
    public void borrar() {
        Libro libro = vista.getLista().getSelectionModel().getSelectedItem();
        if (libro == null) {
            return;
        }

        modelo.eliminar(libro);
        vista.mostrarMensaje("Eliminado: " + libro.getTitulo());
    }

    /**
     * Abre la ventana para crear un libro nuevo.
     */
    public void nuevoLibro() {
        VistaNuevoLIbro vistaNueva = new VistaNuevoLIbro();
        Stage dialogo = new Stage();
        dialogo.setTitle("Nuevo libro");
        dialogo.setScene(new Scene(vistaNueva.getRaiz(), 400, 300));
        dialogo.setResizable(false);

        new ControladorNuevoLibro(modelo, vistaNueva, dialogo);
        dialogo.show();
    }

    /**
     * muestra un mensaje informativo sobre la aplicacion en la barra de estado.
     */
    public void acercaDe() {
        vista.mostrarMensaje("Gestion de Biblioteca - aplicacion JavaFX con MVC");
    }

    /**
     * refresca la lista mantiene la seleccion y muestra un mensaje en la barra.
     *
     * @param libro libro afectado por el cambio
     * @param mensaje texto a mostrar en la barra de estado
     */
    public void refrescar(Libro libro, String mensaje) {
        filtrar();
        vista.getLista().getSelectionModel().select(libro);
        actualizarSeleccion();
        vista.mostrarMensaje(mensaje);
    }

    /**
     * Actualiza la ficha y el estado de los botones segun el libro seleccionado.
     */
    public void actualizarSeleccion() {
        Libro libro = vista.getLista().getSelectionModel().getSelectedItem();
        if (libro == null) {
            vista.mostrarFicha(null);
            vista.actualizarEstadoAcciones(false, false);
        } else {
            vista.mostrarFicha(libro);
            vista.actualizarEstadoAcciones(true, libro.isDisponible());
        }
    }

    /**
     * Actualiza el contador de libros visibles frente al total.
     */
    public void contar() {
        vista.mostrarContador(librosFiltrados.size(), modelo.getLibros().size());
    }

    /**
     * Aplica el estado inicial de la lista seleccion y mensaje de carga.
     */
    public void cargarTodo() {
        filtrar();
        actualizarSeleccion();
        vista.mostrarMensaje("Catalogo cargado.");
    }
}