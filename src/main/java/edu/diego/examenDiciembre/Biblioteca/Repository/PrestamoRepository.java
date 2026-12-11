package edu.diego.examenDiciembre.Biblioteca.Repository;

import javax.swing.text.html.parser.Entity;
import org.springframework.data.jpa.repository.JpaRepository;
import edu.diego.examenDiciembre.Biblioteca.Entity.Prestamo;

public interface PrestamoRepository extends JpaRepository<Entity, Prestamo> {

}
