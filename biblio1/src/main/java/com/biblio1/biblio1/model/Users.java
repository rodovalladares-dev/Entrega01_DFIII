package com.biblio1.biblio1.model;

// Importa las anotaciones de JPA para mapear la clase a una tabla
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
// Importa anotaciones de validación para controlar datos obligatorios
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

// Indica que esta clase representa una entidad de base de datos
@Entity

// Indica el nombre exacto de la tabla en Oracle
@Table(name = "GESUSER")
public class Users {

    // Indica que este atributo es la clave primaria
    @Id

    // Indica que el valor será generado automáticamente
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Valida que el título no venga vacío ni en blanco

    /**
     * Valida que el título no venga vacío ni en blanco
     * 
     * @NotBlank(message = "El título es obligatorio")
     *                   Valida que el autor no venga vacío ni en blanco
     * @NotBlank(message = "El autor es obligatorio")
     */

    @NotBlank(message = "El nombre es obligatorio")
    @Size(min = 5, max = 200, message = "El nombre debe tener entre 5 y 200 caracteres")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$", message = "El nombre solo puede contener letras y espacios")
    @Column(name = "NOMBRE", nullable = false, length = 200)
    private String nombre;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Debe proporcionar un formato de correo válido")
    @Size(max = 100, message = "El email no puede exceder los 100 caracteres")
    @Column(name = "EMAIL", nullable = false, length = 100, unique = true)
    private String email;

    // Valida que el año sea cero o positivo
    // @PositiveOrZero(message = "El año de publicación debe ser mayor o igual a 0")

    @NotNull(message = "El rol es obligatorio")
    // private Integer rol;

    // Mapea este atributo a la columna GENERO
    // @Column(name = "ROL", length = 100)
    private Integer rol;

    // Mapea este atributo Java a la columna ANIO_PUBLICACION de Oracle
    @Column(name = "FECHA_REG")
    private String fecha_reg;

    // Valida que el género no venga vacío ni en blanco
    // @NotBlank(message = "El género es obligatorio")

    // Por esto:

    // Constructor vacío obligatorio para JPA
    public Users() {
    }

    // Constructor con parámetros para facilitar creación de objetos
    public Users(Long id, String nombre, String email, Integer rol, String fecha_reg) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.rol = rol;
        this.fecha_reg = fecha_reg;

    }

    // Devuelve el id del usuario
    public Long getId() {
        return id;
    }

    // Asigna el id del usuario
    public void setId(Long id) {
        this.id = id;
    }

    // Devuelve el título del libro
    public String getNombre() {
        return nombre;
    }

    // Asigna el título del libro
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Devuelve el autor del libro
    public String getEmail() {
        return email;
    }

    // Asigna el autor del libro
    public void setEmail(String email) {
        this.email = email;
    }

    // Devuelve el rol
    public Integer getRol() {
        return rol;
    }

    // Asigna el rol
    public void setRol(Integer rol) {
        this.rol = rol;
    }

    // Devuelve la fecha de registro
    public String getFecha() {
        return fecha_reg;
    }

    // Asigna la fecha de registro
    public void setFecha(String fecha_reg) {
        this.fecha_reg = fecha_reg;
    }
}
