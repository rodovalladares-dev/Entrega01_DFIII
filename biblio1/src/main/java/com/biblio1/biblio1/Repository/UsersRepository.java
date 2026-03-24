package com.biblio1.biblio1.Repository;

// Importa la entidad Libro, que será administrada por este repository
import com.biblio1.biblio1.model.Users;
// Importa JpaRepository, que entrega operaciones CRUD ya implementadas
import org.springframework.data.jpa.repository.JpaRepository;

// Define una interfaz repository para trabajar con la entidad Libro
// JpaRepository<Libro, Long> significa:
// - Libro: la entidad que manejará este repository
// - Long: el tipo de dato de la clave primaria (id)
public interface UsersRepository extends JpaRepository<Users, Long> {
}
