# Gestion de Biblioteca (JavaFX)

Aplicacion de escritorio en Java y JavaFX con arquitectura MVC para gestionar un catalogo de libros: filtrar por texto, genero y disponibilidad, ver la ficha, prestar y devolver, eliminar libros y anadir libros nuevos.

## Capturas

### Ventana con filtros aplicados
![Ventana con filtros aplicados](capturas/filtros.png)

### Menu contextual sobre un libro prestado
![Menu contextual sobre libro prestado](capturas/contextual.png)

### Dialogo de nuevo libro con aviso
![Dialogo de nuevo libro con aviso](capturas/nuevo_libro_error.png)

## Arquitectura MVC

- **`BibliotecaApp`**: arranca la aplicacion, crea el modelo, la vista principal y el controlador principal y muestra la ventana.
- **`modelo.Libro`**: guarda los datos de un libro y los metodos `prestar()` y `devolver()`.
- **`modelo.Biblioteca`**: guarda la lista de libros y permite agregar, eliminar, buscar duplicados, sacar generos y cargar los datos de ejemplo.
- **`vista.VistaPrincipal`**: dibuja la ventana principal en un `BorderPane` (menu, filtros, lista, ficha y barra de estado).
- **`vista.VistaNuevoLIbro`**: dibuja el formulario para anadir un libro nuevo (titulo, autor, ano, paginas, genero, aviso y botones).
- **`controlador.ControladorPrincipal`**: enlaza `Biblioteca` y `VistaPrincipal`, filtra la lista, actualiza la ficha y el contador y maneja las acciones del menu y la lista.
- **`controlador.ControladorNuevoLibro`**: valida los campos del formulario de nuevo libro y lo anade al modelo.

Si manana los libros se guardaran en un fichero, solo cambiaria la capa del modelo (`Biblioteca` o una clase en `modelo` para leer y escribir el fichero); las vistas y los controladores no tendrian que tocarse.

## Eventos (E1-E7)

| Requisito | Control | Evento o propiedad | Metodo del controlador | Que se actualiza en la vista |
| :--- | :--- | :--- | :--- | :--- |
| E1 | Campo de busqueda | `textProperty()` | `filtrar()` | La lista de libros y el contador |
| E2 | Combo de genero y radios de estado | `valueProperty()` / `selectedToggleProperty()` | `filtrar()` | La lista de libros y el contador |
| E3 | Lista de libros | `selectedItemProperty()` | `actualizarSeleccion()` | La ficha del libro y los botones/opciones activos |
| E4 | Opciones *Prestar* y *Devolver* | `setOnAction` | `prestar()` / `devolver()` | El estado en la ficha, la lista, las opciones y la barra de estado |
| E5 | *Nuevo libro...*, *Guardar* y *Cancelar* | `setOnAction` | `nuevoLibro()` / `guardar()` | Abre el dialogo; al guardar, anade el libro y refresca lista, generos y contador |
| E6 | *Eliminar* (menu contextual) | `setOnAction` | `borrar()` | Quita el libro de la lista, refresca generos y contador, limpia ficha y avisa en la barra |
| E7 | *Salir* | `setOnAction` | `ponerMenu()` (`stage.close()`) | Cierra la ventana |

## Usabilidad (U1-U4)

- **Menu principal (U1):** *Archivo* (*Nuevo libro...*, *Salir*), *Libro* (*Prestar*, *Devolver*) y *Ayuda* (*Acerca de*).
- **Menu contextual (U2):** clic derecho sobre un libro de la lista para mostrar *Eliminar*.
- **Reparto de acciones (U3):** filtros a la izquierda, acciones generales y de estado en el menu superior y eliminar en el clic derecho de la lista.

### Mensajes de la aplicacion (U4)

| Situacion | Texto | Donde aparece |
| :--- | :--- | :--- |
| Inicio de la vista | `Listo.` | Barra de estado inferior |
| Carga del catalogo | `Catalogo cargado.` | Barra de estado inferior |
| Sin libro seleccionado | `Selecciona un libro` | Panel de ficha |
| Prestar libro disponible | `Prestado: <titulo>` | Barra de estado inferior |
| Libro ya prestado | `El libro ya esta prestado.` | Barra de estado inferior |
| Devolver libro prestado | `Devuelto: <titulo>` | Barra de estado inferior |
| Libro ya disponible | `El libro ya esta disponible.` | Barra de estado inferior |
| Eliminar libro | `Eliminado: <titulo>` | Barra de estado inferior |
| Pulsar *Acerca de* | `Gestion de Biblioteca - aplicacion JavaFX con MVC` | Barra de estado inferior |
| Faltan titulo, autor o genero | `Debes rellenar titulo, autor y genero.` | Aviso en el dialogo de nuevo libro |
| Libro duplicado | `Ya existe un libro con ese titulo y autor.` | Aviso en el dialogo de nuevo libro |
| Error al agregar en el modelo | `No se pudo añadir el libro.` | Aviso en el dialogo de nuevo libro |

## Pruebas

| N.º | Accion | Resultado esperado | Resultado obtenido | Incidencia |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Escribir `un` en la busqueda | La lista muestra solo libros con `un` en el titulo o el autor, y el contador se actualiza | | |
| 2 | Elegir un genero y marcar *Disponibles* | La lista muestra solo los libros disponibles de ese genero y el contador se actualiza | | |
| 3 | Seleccionar un libro prestado y abrir el menu *Libro* | *Prestar* deshabilitado y *Devolver* habilitado | | |
| 4 | Seleccionar un libro prestado y pulsar *Devolver* | Pasa a disponible, se actualiza la ficha y sale el mensaje en la barra de estado | | |
| 5 | Abrir *Nuevo libro...*, rellenar datos y pulsar *Guardar* | Se anade el libro, se cierra el dialogo y se actualiza la lista y el contador | | |
| 6 | Guardar un libro nuevo sin autor | Aviso indicando que falta el autor; el dialogo sigue abierto | | |
| 7 | Guardar un libro nuevo duplicado | Aviso de que ya existe; el dialogo sigue abierto y no se duplica | | |
| 8 | Abrir *Nuevo libro...* y pulsar *Cancelar* | Se cierra el dialogo sin anadir ningun libro | | |
| 9 | Clic derecho sobre un libro y pulsar *Eliminar* | Se borra el libro, se actualiza el contador y sale el mensaje en la barra de estado | | |
| 10 | Pulsar *Archivo -> Salir* | Se cierra la aplicacion | | |
