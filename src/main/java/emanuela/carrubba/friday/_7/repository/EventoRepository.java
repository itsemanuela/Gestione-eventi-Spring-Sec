package emanuela.carrubba.friday._7.repository;

import emanuela.carrubba.friday._7.entities.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventoRepository extends JpaRepository<Evento, Long> {
}
