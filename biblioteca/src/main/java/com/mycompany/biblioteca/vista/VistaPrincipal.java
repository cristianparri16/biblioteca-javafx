package com.mycompany.biblioteca.vista;

import com.mycompany.biblioteca.modelo.Libro;
import java.util.Set;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioButton;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Vista principal de la aplicacion con sus cinco zonas.
 */
public class VistaPrincipal {

    private final BorderPane raiz = new BorderPane();

    private MenuItem itemNuevoLibro;
    private MenuItem itemSalir;
    private MenuItem itemPrestar;
    private MenuItem itemDevolver;
    private MenuItem itemAcercaDe;

    private TextField txtBusqueda;
    private ComboBox<String> cbGenero;
    private ToggleGroup grupoDisponibilidad;
    private RadioButton rbTodos;
    private RadioButton rbDisponibles;
    private RadioButton rbPrestados;

    private ListView<Libro> listaLibros;
    private MenuItem itemEliminar;
    private Label lblContador;

    private Label lblSinSeleccion;
    private GridPane gridFicha;
    private Label lblTitulo;
    private Label lblAutor;
    private Label lblAnio;
    private Label lblPaginas;
    private Label lblGenero;
    private Label lblEstado;

    private Label lblEstadoBarra;

    /**
     * Crea la ventana principal y monta todas sus zonas.
     */
    public VistaPrincipal() {
        raiz.setTop(crearMenu());
        raiz.setLeft(crearFiltros());
        raiz.setCenter(crearLista());
        raiz.setRight(crearFicha());
        raiz.setBottom(crearBarraEstado());

        mostrarFicha(null);
        mostrarContador(0, 0);
        mostrarMensaje("Listo.");
    }

    /**
     * Devuelve el panel principal.
     *
     * @return BorderPane raiz
     */
    public BorderPane getRaiz() {
        return raiz;
    }

    /**
     * Devuelve la opcion de menu para crear un libro nuevo.
     *
     * @return MenuItem de nuevo libro
     */
    public MenuItem getItemNuevoLibro() {
        return itemNuevoLibro;
    }

    /**
     * Devuelve la opcion de menu para salir.
     *
     * @return MenuItem de salir
     */
    public MenuItem getItemSalir() {
        return itemSalir;
    }

    /**
     * Devuelve la opcion de menu para prestar un libro.
     *
     * @return MenuItem de prestar
     */
    public MenuItem getItemPrestar() {
        return itemPrestar;
    }

    /**
     * Devuelve la opcion de menu para devolver un libro.
     *
     * @return MenuItem de devolver
     */
    public MenuItem getItemDevolver() {
        return itemDevolver;
    }

    /**
     * Devuelve la opcion de menu Acerca de.
     *
     * @return MenuItem de acerca de
     */
    public MenuItem getItemAcercaDe() {
        return itemAcercaDe;
    }

    /**
     * Devuelve el campo de texto de busqueda.
     *
     * @return TextField de busqueda
     */
    public TextField getCampoBusqueda() {
        return txtBusqueda;
    }

    /**
     * Devuelve el desplegable de generos.
     *
     * @return ComboBox de generos
     */
    public ComboBox<String> getComboGenero() {
        return cbGenero;
    }

    /**
     * Devuelve el grupo de botones de disponibilidad.
     *
     * @return ToggleGroup de disponibilidad
     */
    public ToggleGroup getGrupoDisponibilidad() {
        return grupoDisponibilidad;
    }

    /**
     * Devuelve el boton de radio para ver todos los libros.
     *
     * @return RadioButton de todos
     */
    public RadioButton getRadioTodos() {
        return rbTodos;
    }

    /**
     * Devuelve el boton de radio para ver libros disponibles.
     *
     * @return RadioButton de disponibles
     */
    public RadioButton getRadioDisponibles() {
        return rbDisponibles;
    }

    /**
     * Devuelve el boton de radio para ver libros prestados.
     *
     * @return RadioButton de prestados
     */
    public RadioButton getRadioPrestados() {
        return rbPrestados;
    }

    /**
     * Devuelve la lista de libros del centro.
     *
     * @return ListView de libros
     */
    public ListView<Libro> getLista() {
        return listaLibros;
    }

    /**
     * Devuelve la opcion de eliminar del menu contextual.
     *
     * @return MenuItem de eliminar
     */
    public MenuItem getItemEliminar() {
        return itemEliminar;
    }

    /**
     * Actualiza el contador de libros visibles y totales.
     *
     * @param visibles libros que se muestran ahora
     * @param total libros totales del catalogo
     */
    public void mostrarContador(int visibles, int total) {
        lblContador.setText("Mostrando " + visibles + " de " + total + " libros");
    }

    /**
     * Muestra los datos del libro seleccionado o un aviso si no hay ninguno.
     *
     * @param libro libro seleccionado o null si no hay seleccion
     */
    public void mostrarFicha(Libro libro) {
        if (libro == null) {
            lblSinSeleccion.setVisible(true);
            lblSinSeleccion.setManaged(true);
            gridFicha.setVisible(false);
            gridFicha.setManaged(false);
            return;
        }

        lblSinSeleccion.setVisible(false);
        lblSinSeleccion.setManaged(false);
        gridFicha.setVisible(true);
        gridFicha.setManaged(true);

        lblTitulo.setText(libro.getTitulo());
        lblAutor.setText(libro.getAutor());
        lblAnio.setText(String.valueOf(libro.getAnio()));
        lblPaginas.setText(libro.getPaginas() + " paginas");
        lblGenero.setText(libro.getGenero());

        if (libro.isDisponible()) {
            lblEstado.setText("Disponible");
            lblEstado.setTextFill(Color.DARKGREEN);
        } else {
            lblEstado.setText("Prestado");
            lblEstado.setTextFill(Color.FIREBRICK);
        }
    }

    /**
     * Carga los generos en el ComboBox y deja "Todos" como primera opcion.
     *
     * @param generos conjunto de generos del catalogo
     */
    public void actualizarGeneros(Set<String> generos) {
        String anterior = cbGenero.getValue();
        var items = FXCollections.<String>observableArrayList();
        items.add("Todos");
        items.addAll(generos);
        cbGenero.setItems(items);

        if (anterior != null && items.contains(anterior)) {
            cbGenero.setValue(anterior);
        } else {
            cbGenero.setValue("Todos");
        }
    }

    /**
     * Activa o desactiva prestar, devolver y eliminar segun la seleccion.
     *
     * @param haySeleccion true si hay un libro seleccionado
     * @param disponible true si el libro seleccionado esta disponible
     */
    public void actualizarEstadoAcciones(boolean haySeleccion, boolean disponible) {
        itemPrestar.setDisable(!haySeleccion || !disponible);
        itemDevolver.setDisable(!haySeleccion || disponible);
        itemEliminar.setDisable(!haySeleccion);
    }

    /**
     * Escribe un mensaje en la barra de estado de abajo.
     *
     * @param texto mensaje a mostrar
     */
    public void mostrarMensaje(String texto) {
        lblEstadoBarra.setText(texto);
    }

    /**
     * Crea la barra superior de menus.
     *
     * @return MenuBar de la aplicacion
     */
    public MenuBar crearMenu() {
        Menu menuArchivo = new Menu("Archivo");
        itemNuevoLibro = new MenuItem("Nuevo libro...");
        itemNuevoLibro.setAccelerator(new KeyCodeCombination(KeyCode.N, KeyCombination.SHORTCUT_DOWN));
        itemSalir = new MenuItem("Salir");
        itemSalir.setAccelerator(new KeyCodeCombination(KeyCode.Q, KeyCombination.SHORTCUT_DOWN));
        menuArchivo.getItems().addAll(itemNuevoLibro, new SeparatorMenuItem(), itemSalir);

        Menu menuLibro = new Menu("Libro");
        itemPrestar = new MenuItem("Prestar");
        itemDevolver = new MenuItem("Devolver");
        itemPrestar.setDisable(true);
        itemDevolver.setDisable(true);
        menuLibro.getItems().addAll(itemPrestar, itemDevolver);

        Menu menuAyuda = new Menu("Ayuda");
        itemAcercaDe = new MenuItem("Acerca de");
        menuAyuda.getItems().add(itemAcercaDe);

        MenuBar menuBar = new MenuBar();
        menuBar.getMenus().addAll(menuArchivo, menuLibro, menuAyuda);
        return menuBar;
    }

    /**
     * Crea el panel lateral izquierdo de filtros.
     *
     * @return VBox con los controles de filtro
     */
    public VBox crearFiltros() {
        VBox panel = new VBox(10);
        panel.setPadding(new Insets(15));
        panel.setPrefWidth(210);

        Label titulo = new Label("Filtros");
        titulo.setFont(Font.font("System", FontWeight.BOLD, 14));

        txtBusqueda = new TextField();
        txtBusqueda.setPromptText("Titulo o autor");

        cbGenero = new ComboBox<>();
        cbGenero.getItems().add("Todos");
        cbGenero.setValue("Todos");
        cbGenero.setMaxWidth(Double.MAX_VALUE);

        grupoDisponibilidad = new ToggleGroup();
        rbTodos = new RadioButton("Todos");
        rbDisponibles = new RadioButton("Disponibles");
        rbPrestados = new RadioButton("Prestados");
        rbTodos.setToggleGroup(grupoDisponibilidad);
        rbDisponibles.setToggleGroup(grupoDisponibilidad);
        rbPrestados.setToggleGroup(grupoDisponibilidad);
        rbTodos.setSelected(true);

        VBox cajaRadios = new VBox(6, rbTodos, rbDisponibles, rbPrestados);

        panel.getChildren().addAll(
                titulo,
                new Label("Buscar"),
                txtBusqueda,
                new Label("Genero"),
                cbGenero,
                new Label("Disponibilidad"),
                cajaRadios
        );
        return panel;
    }

    /**
     * Crea la zona central con la lista de libros y el contador.
     *
     * @return VBox del catalogo central
     */
    public VBox crearLista() {
        VBox centro = new VBox(10);
        centro.setPadding(new Insets(15));

        Label titulo = new Label("Catalogo");
        titulo.setFont(Font.font("System", FontWeight.BOLD, 14));

        listaLibros = new ListView<>();
        listaLibros.setMaxHeight(Double.MAX_VALUE);
        VBox.setVgrow(listaLibros, Priority.ALWAYS);

        itemEliminar = new MenuItem("Eliminar");
        itemEliminar.setDisable(true);
        listaLibros.setContextMenu(new ContextMenu(itemEliminar));

        lblContador = new Label();

        centro.getChildren().addAll(titulo, listaLibros, lblContador);
        return centro;
    }

    /**
     * Crea el panel lateral derecho con la ficha del libro.
     *
     * @return VBox de la ficha
     */
    public VBox crearFicha() {
        VBox derecha = new VBox(12);
        derecha.setPadding(new Insets(15));
        derecha.setPrefWidth(250);

        Label titulo = new Label("Ficha del libro");
        titulo.setFont(Font.font("System", FontWeight.BOLD, 14));

        lblSinSeleccion = new Label("Selecciona un libro");

        gridFicha = new GridPane();
        gridFicha.setHgap(10);
        gridFicha.setVgap(8);

        lblTitulo = new Label();
        lblTitulo.setWrapText(true);
        lblAutor = new Label();
        lblAutor.setWrapText(true);
        lblAnio = new Label();
        lblPaginas = new Label();
        lblGenero = new Label();
        lblEstado = new Label();
        lblEstado.setFont(Font.font("System", FontWeight.BOLD, 12));

        gridFicha.add(new Label("Titulo:"), 0, 0);
        gridFicha.add(lblTitulo, 1, 0);
        gridFicha.add(new Label("Autor:"), 0, 1);
        gridFicha.add(lblAutor, 1, 1);
        gridFicha.add(new Label("Ano:"), 0, 2);
        gridFicha.add(lblAnio, 1, 2);
        gridFicha.add(new Label("Paginas:"), 0, 3);
        gridFicha.add(lblPaginas, 1, 3);
        gridFicha.add(new Label("Genero:"), 0, 4);
        gridFicha.add(lblGenero, 1, 4);
        gridFicha.add(new Label("Estado:"), 0, 5);
        gridFicha.add(lblEstado, 1, 5);

        Label ayuda = new Label(
                "Para prestar o devolver, usa el menu Libro. Para eliminar, clic derecho sobre el libro en la lista."
        );
        ayuda.setWrapText(true);
        ayuda.setTextFill(Color.DIMGRAY);

        derecha.getChildren().addAll(titulo, lblSinSeleccion, gridFicha, ayuda);
        return derecha;
    }

    /**
     * Crea la barra de estado inferior.
     *
     * @return HBox de la barra de estado
     */
    public HBox crearBarraEstado() {
        HBox barra = new HBox(10);
        barra.setPadding(new Insets(8, 15, 8, 15));
        lblEstadoBarra = new Label();
        barra.getChildren().add(lblEstadoBarra);
        return barra;
    }
}