# Gestion de Biblioteca (JavaFX - MVC)

Aplicacion de escritorio en Java y JavaFX con arquitectura MVC para gestionar un catalogo de libros: buscar y filtrar por texto, genero y disponibilidad, ver la ficha de cada libro, prestar y devolver ejemplares, eliminar libros y anadir nuevos libros.

## Capturas

### 1. Ventana principal con filtros aplicados
![Ventana con filtros aplicados](capturas/filtros.png)

### 2. Menu contextual abierto sobre un libro prestado
![Menu contextual sobre libro prestado](capturas/contextual.png)

### 3. Dialogo de nuevo libro con aviso
![Dialogo de nuevo libro con aviso](capturas/nuevo_libro_error.png)

---

## Arquitectura MVC

El proyecto se organiza en paquetes dentro de `com.mycompany.biblioteca`:

- **`BibliotecaApp`**: arranca la aplicacion, crea el modelo con datos de ejemplo, instancia `VistaPrincipal` y `ControladorPrincipal` y muestra la ventana.
- **`modelo.Libro`**: representa un libro con titulo, autor, ano, paginas, genero y disponibilidad, con los metodos `prestar()` y `devolver()`.
- **`modelo.Biblioteca`**: guarda la lista observable de libros (`ObservableList<Libro>`), permite agregar, eliminar, comprobar duplicados (`existe`), obtener generos (`generos()`) y cargar el catalogo inicial (`conDatosDeEjemplo()`).
- **`vista.VistaPrincipal`**: monta la ventana principal en un `BorderPane` con menu superior, panel de filtros a la izquierda, lista en el centro, ficha a la derecha y barra de estado abajo, sin logica ni eventos.
- **`vista.VistaNuevoLIbro`**: construye el formulario para crear un libro nuevo con campos de texto, `Spinner` para ano y paginas, `ComboBox` de genero, etiqueta de error y botones *Guardar* y *Cancelar*.
- **`controlador.ControladorPrincipal`**: conecta `Biblioteca` con `VistaPrincipal`, filtra la lista, actualiza la ficha y el contador y gestiona las acciones de prestar, devolver, eliminar, abrir nuevo libro, salir y acerca de.
- **`controlador.ControladorNuevoLibro`**: controla la ventana de nuevo libro, valida los campos, comprueba duplicados y anade el libro a `Biblioteca`.

### Que cambiaria si los libros se guardaran en un fichero

Solo cambiaria la capa del modelo (`Biblioteca` o una clase auxiliar en `com.mycompany.biblioteca.modelo`) para leer y guardar los libros en un fichero al iniciar o modificar el catalogo. Las vistas y los controladores no tendrian que cambiarse.

---

## Eventos (E1–E7)

| Requisito | Control | Evento o propiedad | Metodo del controlador | Que se actualiza en la vista |
| :--- | :--- | :--- | :--- | :--- |
| **E1** | `txtBusqueda` (`TextField`) | `textProperty()` (`addListener`) | `ControladorPrincipal.filtrar()` | Se actualiza la `ListView` central y el contador de libros. |
| **E2** | `cbGenero` (`ComboBox`) y `grupoDisponibilidad` (`ToggleGroup`) | `valueProperty()` / `selectedToggleProperty()` (`addListener`) | `ControladorPrincipal.filtrar()` | Se actualiza la `ListView` central y el contador de libros. |
| **E3** | `listaLibros` (`ListView`) | `selectedItemProperty()` (`addListener`) | `ControladorPrincipal.actualizarSeleccion()` | Se muestra la ficha a la derecha y se actualizan *Prestar*, *Devolver* y *Eliminar*. |
| **E4** | `itemPrestar` / `itemDevolver` (`MenuItem`) | `setOnAction` | `ControladorPrincipal.prestar()` / `devolver()` | Cambia el estado en la ficha, refresca la lista, actualiza botones y muestra mensaje en la barra de estado. |
| **E5** | `itemNuevoLibro` (`MenuItem`) y `btnGuardar` / `btnCancelar` (`Button`) | `setOnAction` | `ControladorPrincipal.nuevoLibro()` / `ControladorNuevoLibro.guardar()` | Abre el dialogo; si es valido anade el libro, actualiza generos y contador y selecciona el libro. |
| **E6** | `itemEliminar` (`MenuItem` contextual) | `setOnAction` | `ControladorPrincipal.borrar()` | Elimina el libro del catalogo, actualiza generos y contador, limpia la ficha y muestra mensaje en la barra. |
| **E7** | `itemSalir` (`MenuItem`) | `setOnAction` | `ControladorPrincipal.ponerMenu()` (`stage.close()`) | Cierra la ventana de la aplicacion. |

---

## Usabilidad (U1–U4)

### Reparto de acciones (U1–U3)

- **Menu principal (`U1`):** *Archivo* (*Nuevo libro...* con `Ctrl+N` y *Salir* con `Ctrl+Q`), *Libro* (*Prestar* y *Devolver*, habilitadas segun el libro seleccionado) y *Ayuda* (*Acerca de*).
- **Menu contextual (`U2`):** clic derecho sobre un libro de la lista para mostrar *Eliminar*.
- **Distribucion (`U3`):** los filtros quedan siempre a la izquierda, las acciones de menu y estado de libro arriba y el borrado puntual de un elemento en el menu contextual de la lista.

### Mensajes de la aplicacion (U4)

| Situacion | Texto | Donde aparece |
| :--- | :--- | :--- |
| Inicio de la vista | `Listo.` | Barra de estado inferior (`lblEstadoBarra`) |
| Carga inicial del catalogo | `Catalogo cargado.` | Barra de estado inferior (`lblEstadoBarra`) |
| Sin libro seleccionado | `Selecciona un libro` | Panel de ficha a la derecha (`lblSinSeleccion`) |
| Prestar un libro disponible | `Prestado: <titulo>` | Barra de estado inferior (`lblEstadoBarra`) |
| Libro ya prestado | `El libro ya esta prestado.` | Barra de estado inferior (`lblEstadoBarra`) |
| Devolver un libro prestado | `Devuelto: <titulo>` | Barra de estado inferior (`lblEstadoBarra`) |
| Libro ya disponible | `El libro ya esta disponible.` | Barra de estado inferior (`lblEstadoBarra`) |
| Eliminar un libro | `Eliminado: <titulo>` | Barra de estado inferior (`lblEstadoBarra`) |
| Pulsar *Acerca de* | `Gestion de Biblioteca - aplicacion JavaFX con MVC` | Barra de estado inferior (`lblEstadoBarra`) |
| Faltan titulo, autor o genero al guardar | `Debes rellenar titulo, autor y genero.` | Etiqueta de error del dialogo (`lblError`) |
| Libro duplicado al guardar | `Ya existe un libro con ese titulo y autor.` | Etiqueta de error del dialogo (`lblError`) |
| Error al agregar en el modelo | `No se pudo añadir el libro.` | Etiqueta de error del dialogo (`lblError`) |

---

## Pruebas

| N.º | Accion | Resultado esperado | Resultado obtenido | Incidencia |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Escribir `un` en la busqueda | La lista muestra solo libros con `un` en el titulo o el autor, y el contador se actualiza | | |
| 2 | Seleccionar un libro prestado y abrir el menu *Libro* | *Prestar* deshabilitado y *Devolver* habilitado | | |
| 3 | Guardar un libro nuevo sin autor | Aviso indicando que falta el autor; el dialogo sigue abierto | | |
| 4 | Abrir *Nuevo libro...* y pulsar *Cancelar* | Se cierra el dialogo sin anadir ningun libro | | |
| 5 | Filtrar por un genero y por *Disponibles* | Solo aparecen los libros disponibles de ese genero y se actualiza el contador | | |
| 6 | Devolver un libro prestado desde el menu *Libro* | Pasa a disponible, se actualiza la ficha y muestra aviso en la barra de estado | | |
| 7 | Guardar un libro nuevo con titulo y autor repetidos | Muestra aviso de duplicado y no se anade al catalogo | | |
| 8 | Clic derecho sobre un libro y pulsar *Eliminar* | Se borra el libro de la lista, se actualiza el contador y aparece mensaje en la barra de estado | | |
| 9 | Pulsar *Archivo -> Salir* | Se cierra la aplicacion | | |
