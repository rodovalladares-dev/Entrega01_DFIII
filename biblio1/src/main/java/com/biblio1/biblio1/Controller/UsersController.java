package com.biblio1.biblio1.Controller;

// Importa la clase Libro.
// Esta clase representa el objeto que se enviará y recibirá como JSON.
import com.biblio1.biblio1.model.Users;

// Importa la capa de servicio.
// El controller no habla directo con la base de datos;
// toda la lógica pasa primero por el service.
import com.biblio1.biblio1.Service.UsersService;

// Importa las anotaciones necesarias para construir una API REST.
import org.springframework.web.bind.annotation.*;

// Importa List para poder devolver una lista de libros.
import java.util.List;

// Importa Optional para representar que una búsqueda puede o no encontrar resultado.
import java.util.Optional;

// Marca esta clase como un controlador REST.
// Spring convertirá automáticamente los objetos Java a JSON.
@RestController

// Define la ruta base de este controlador.
// Todos los endpoints de esta clase comenzarán con /libros
@RequestMapping("usuarios")
public class UsersController {

    // Referencia al servicio de libros.
    // Desde aquí se llamarán los métodos que contienen la lógica del sistema.
    private final UsersService usuarioService;

    // Constructor con inyección de dependencias.
    // Spring Boot entrega automáticamente una instancia de LibroService.
    public UsersController(UsersService usuarioService) {
        this.usuarioService = usuarioService;
    }

    // ==========================================================
    // LISTAR TODOS LOS LIBROS
    // ==========================================================

    // Este método responde a solicitudes HTTP GET sin id.
    // Ejemplo:
    // GET http://localhost:8080/libros
    @GetMapping
    public List<Users> obtenerUsuarios() {

        // Llama al service para obtener todos los libros registrados.
        return usuarioService.obtenerTodos();
    }

    // ==========================================================
    // BUSCAR UN LIBRO POR SU ID
    // ==========================================================

    // Este método responde a solicitudes HTTP GET con id en la URL.
    // Ejemplo:
    // GET http://localhost:8080/libros/1
    @GetMapping("/{id}")
    public Optional<Users> obtenerUsuario(@PathVariable Long id) {

        // @PathVariable toma el valor que viene en la URL
        // y lo guarda en el parámetro id.
        //
        // Luego se delega la búsqueda al service.
        return usuarioService.obtenerPorId(id);
    }

    // ==========================================================
    // CREAR UN NUEVO LIBRO
    // ==========================================================

    // Este método responde a solicitudes HTTP POST.
    // Ejemplo:
    // POST http://localhost:8080/libros
    //
    // El libro viaja en el body de la petición en formato JSON.
    @PostMapping
    public Users crearLibro(@RequestBody Users user) {

        // @RequestBody convierte automáticamente el JSON recibido
        // en un objeto Java de tipo Libro.
        //
        // Luego se llama al service para guardar el libro en Oracle.
        return usuarioService.guardar(user);
    }

    // ==========================================================
    // ACTUALIZAR UN LIBRO EXISTENTE
    // ==========================================================

    // Este método responde a solicitudes HTTP PUT.
    // Ejemplo:
    // PUT http://localhost:8080/libros/1
    //
    // El id del libro va en la URL.
    // Los nuevos datos del libro viajan en el body.
    @PutMapping("/{id}")
    public Optional<Users> actualizarLibro(@PathVariable Long id, @RequestBody Users user) {

        // Se envía al service el id a modificar
        // junto con los nuevos datos del libro.
        return usuarioService.actualizar(id, user);
    }

    // ==========================================================
    // ELIMINAR UN LIBRO POR SU ID
    // ==========================================================

    // Este método responde a solicitudes HTTP DELETE.
    // Ejemplo:
    // DELETE http://localhost:8080/libros/1
    @DeleteMapping("/{id}")
    public boolean eliminarLibro(@PathVariable Long id) {

        // Llama al service para eliminar el libro.
        //
        // Retorna:
        // true -> si el libro existía y fue eliminado
        // false -> si no existía
        return usuarioService.eliminar(id);
    }
}
