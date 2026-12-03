package com.mycompany.biblioteca.vista;

import java.util.Set;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

/**
 * Vista para dar de alta un nuevo libro.
 */
public class VistaNuevoLIbro {

    private final VBox raiz = new VBox(12);

    private TextField txtTitulo;
    private TextField txtAutor;
    private Spinner<Integer> spAño;
    private Spinner<Integer> spPaginas;
    private ComboBox<String> cbGenero;
    private Label lblError;
    private Button btnGuardar;
    private Button btnCancelar;

    /**
     * Crea el formulario con los campos de un libro y los botones.
     */
    public VistaNuevoLIbro() {
        raiz.setPadding(new Insets(15));

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        txtTitulo = new TextField();
        txtTitulo.setPromptText("Titulo del libro");
        txtTitulo.setPrefWidth(280);

        txtAutor = new TextField();
        txtAutor.setPromptText("Autor");
        txtAutor.setPrefWidth(280);

        spAño = new Spinner<>(1, 2026, 2026);
        spAño.setEditable(true);
        spAño.setPrefWidth(140);

        spPaginas = new Spinner<>(1, 5000, 1);
        spPaginas.setEditable(true);
        spPaginas.setPrefWidth(140);

        cbGenero = new ComboBox<>();
        cbGenero.setEditable(true);
        cbGenero.setPromptText("Elige o escribe un genero");
        cbGenero.setPrefWidth(280);

        grid.add(new Label("Titulo:"), 0, 0);
        grid.add(txtTitulo, 1, 0);
        grid.add(new Label("Autor:"), 0, 1);
        grid.add(txtAutor, 1, 1);
        grid.add(new Label("Ano:"), 0, 2);
        grid.add(spAño, 1, 2);
        grid.add(new Label("Paginas:"), 0, 3);
        grid.add(spPaginas, 1, 3);
        grid.add(new Label("Genero:"), 0, 4);
        grid.add(cbGenero, 1, 4);

        lblError = new Label();
        lblError.setTextFill(Color.RED);

        btnCancelar = new Button("Cancelar");
        btnGuardar = new Button("Guardar");
        btnGuardar.setDefaultButton(true);

        HBox cajaBotones = new HBox(10, btnCancelar, btnGuardar);
        cajaBotones.setAlignment(Pos.CENTER_RIGHT);

        raiz.getChildren().addAll(grid, lblError, cajaBotones);
    }

    /**
     * Devuelve el contenedor principal del formulario.
     *
     * @return VBox raiz
     */
    public VBox getRaiz() {
        return raiz;
    }

    /**
     * Rellena el desplegable de generos con los que ya existen.
     *
     * @param generos generos del catalogo
     */
    public void rellenarGeneros(Set<String> generos) {
        cbGenero.setItems(FXCollections.observableArrayList(generos));
    }

    /**
     * Devuelve el campo de titulo.
     *
     * @return TextField de titulo
     */
    public TextField getTxtTitulo() {
        return txtTitulo;
    }

    /**
     * Devuelve el campo de autor.
     *
     * @return TextField de autor
     */
    public TextField getTxtAutor() {
        return txtAutor;
    }

    /**
     * Devuelve el selector de ano.
     *
     * @return Spinner de ano
     */
    public Spinner<Integer> getSpAño() {
        return spAño;
    }

    /**
     * Devuelve el selector de paginas.
     *
     * @return Spinner de paginas
     */
    public Spinner<Integer> getSpPaginas() {
        return spPaginas;
    }

    /**
     * Devuelve el desplegable de genero.
     *
     * @return ComboBox de genero
     */
    public ComboBox<String> getCbGenero() {
        return cbGenero;
    }

    /**
     * Devuelve la etiqueta donde se muestran los errores.
     *
     * @return Label de error
     */
    public Label getLblError() {
        return lblError;
    }

    /**
     * Devuelve el boton de guardar.
     *
     * @return Button de guardar
     */
    public Button getBtnGuardar() {
        return btnGuardar;
    }

    /**
     * Devuelve el boton de cancelar.
     *
     * @return Button de cancelar
     */
    public Button getBtnCancelar() {
        return btnCancelar;
    }
}