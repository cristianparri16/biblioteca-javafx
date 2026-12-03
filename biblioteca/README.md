# Gestion de Biblioteca (JavaFX)

Aplicacion hecha en Java y JavaFX con MVC para gestionar una biblioteca. Permite buscar y filtrar libros, ver su ficha, prestarlos, devolverlos, borrarlos y anadir libros nuevos.

## Capturas

### Ventana con filtros aplicados
![Filtros](capturas/filtros.png)

### Menu contextual sobre un libro prestado
![Menu contextual](capturas/contextual.png)

### Dialogo de nuevo libro con aviso
![Nuevo libro con aviso](capturas/nuevo_libro.png)

## Arquitectura MVC

- **`BibliotecaApp`**: clase principal que arranca la ventana y junta el modelo, la vista y el controlador.
- **`modelo.Libro`**: tiene los datos de cada libro (titulo, autor, ano, paginas, genero y si esta disponible) y los metodos `prestar()` y `devolver()`.
- **`modelo.Biblioteca`**: guarda la lista de libros, mete los libros de ejemplo y tiene los metodos para anadir, borrar, comprobar si ya existe un libro y sacar los generos.
- **`vista.VistaPrincipal`**: monta la pantalla principal con un `BorderPane` (menu arriba, filtros a la izquierda, lista en el centro, ficha a la derecha y barra de estado abajo).
- **`vista.VistaNuevoLIbro`**: monta la ventanita para anadir un libro nuevo con sus campos y los botones Guardar y Cancelar.
- **`controlador.ControladorPrincipal`**: conecta `Biblioteca` con `VistaPrincipal`, hace los filtros, rellena la ficha y controla lo que pasa al pulsar el menu o la lista.
- **`controlador.ControladorNuevoLibro`**: comprueba que los datos del libro nuevo esten bien, mira que no este repetido y lo guarda en `Biblioteca`.

**¿Que cambiaria si los libros se guardaran en un fichero?**
Solo habria que tocar el paquete `modelo` (la clase `Biblioteca` o una clase nueva ahi dentro que lea y guarde el fichero). Las vistas y los controladores se quedarian igual porque siguen llamando a los mismos metodos del modelo.

## Eventos (E1-E7)

| Req. | Control | Evento o propiedad | Metodo del controlador | Que cambia en la vista |
| :--- | :--- | :--- | :--- | :--- |
| E1 | `txtBusqueda` | `textProperty()` | `filtrar()` | Se actualiza la lista y el contador |
| E2 | `cbGenero` y radios de disponibilidad | `valueProperty()` / `selectedToggleProperty()` | `filtrar()` | Se actualiza la lista y el contador |
| E3 | `listaLibros` | `selectedItemProperty()` | `actualizarSeleccion()` | Sale la ficha del libro y se activan o desactivan *Prestar*, *Devolver* y *Eliminar* |
| E4 | `itemPrestar` e `itemDevolver` | `setOnAction` | `prestar()` y `devolver()` | Cambia el estado en la ficha, refresca la lista y pone un mensaje abajo |
| E5 | `itemNuevoLibro`, `btnGuardar` y `btnCancelar` | `setOnAction` | `nuevoLibro()` y `guardar()` | Abre el dialogo; si se guarda bien, sale en la lista y sube el contador |
| E6 | `itemEliminar` (clic derecho) | `setOnAction` | `borrar()` | Quita el libro de la lista, actualiza el contador y avisa abajo |
| E7 | `itemSalir` | `setOnAction` | `ponerMenu()` (`stage.close()`) | Cierra la ventana |

## Usabilidad (U1-U4)

- **Menu principal (U1):** arriba estan *Archivo* (*Nuevo libro...* con `Ctrl+N` y *Salir* con `Ctrl+Q`), *Libro* (*Prestar* y *Devolver*) y *Ayuda* (*Acerca de*).
- **Menu contextual (U2):** al hacer clic derecho encima de un libro de la lista sale *Eliminar*.
- **Reparto de acciones (U3):** los filtros estan fijos a la izquierda para tenerlos siempre a mano, las acciones generales y de prestar/devolver van en el menu de arriba y el boton de eliminar va con clic derecho sobre el libro para no darle sin querer.

### Mensajes de la aplicacion (U4)

| Situacion | Texto | Donde sale |
| :--- | :--- | :--- |
| Al abrir la ventana | `Listo.` | Barra de estado de abajo |
| Al cargar los libros iniciales | `Catalogo cargado.` | Barra de estado de abajo |
| Cuando no hay ningun libro marcado | `Selecciona un libro` | En el panel de la ficha |
| Al prestar un libro | `Prestado: <titulo>` | Barra de estado de abajo |
| Si ya estaba prestado | `El libro ya esta prestado.` | Barra de estado de abajo |
| Al devolver un libro | `Devuelto: <titulo>` | Barra de estado de abajo |
| Si ya estaba disponible | `El libro ya esta disponible.` | Barra de estado de abajo |
| Al borrar un libro | `Eliminado: <titulo>` | Barra de estado de abajo |
| Al pulsar *Acerca de* | `Gestion de Biblioteca - aplicacion JavaFX con MVC` | Barra de estado de abajo |
| Si falta algun dato obligatorio al guardar | Ventana de aviso (*No se puede guardar el libro* / *Falta el autor. Escribelo para poder guardar.*) | Ventana emergente (`Alert`) sobre el dialogo |
| Si el libro ya existe | Ventana de aviso indicando que ya existe el libro | Ventana emergente (`Alert`) sobre el dialogo |

## Pruebas

| N.º | Accion | Resultado esperado | Resultado obtenido | Incidencia |
| :--- | :--- | :--- | :--- | :--- |
| 1 | Escribir `un` en la busqueda | La lista muestra solo libros con `un` en el titulo o el autor, y el contador se actualiza | Bien, filtra los libros con `un` y cambia el contador | Ninguna |
| 2 | Elegir un genero y marcar *Disponibles* | Solo salen los libros disponibles de ese genero y cambia el contador | Bien, salen solo los disponibles de ese genero y se actualiza el contador | Ninguna |
| 3 | Seleccionar un libro prestado y abrir el menu *Libro* | *Prestar* deshabilitado y *Devolver* habilitado | Bien, *Prestar* sale apagado y *Devolver* activo | Ninguna |
| 4 | Seleccionar un libro prestado y darle a *Devolver* | Pasa a disponible, cambia la ficha y sale el mensaje abajo | Bien, cambia a disponible en la ficha y pone el aviso en la barra | Ninguna |
| 5 | Abrir *Nuevo libro...*, rellenar todo y darle a *Guardar* | Se cierra la ventanita, sale en la lista y sube el total del contador | Bien, se guarda el libro, aparece en la lista y sube el total | Ninguna |
| 6 | Guardar un libro nuevo sin autor | Sale la ventana de aviso de que falta el autor; el dialogo sigue abierto | Bien, sale el aviso emergente y al aceptar sigue el dialogo abierto | Ninguna |
| 7 | Guardar un libro nuevo con titulo y autor ya existentes | Sale el aviso de que ya existe y no lo mete otra vez | Bien, avisa de que ya existe y no lo duplica | Ninguna |
| 8 | Abrir *Nuevo libro...* y darle a *Cancelar* | Se cierra el dialogo sin guardar nada | Bien, se cierra sin anadir nada | Ninguna |
| 9 | Clic derecho en un libro y darle a *Eliminar* | Se borra de la lista, baja el contador y sale el aviso abajo | Bien, desaparece de la lista, baja el contador y avisa abajo | Ninguna |
| 10 | Pulsar *Archivo -> Salir* | Se cierra la aplicacion | Bien, se cierra la ventana principal | Ninguna |
