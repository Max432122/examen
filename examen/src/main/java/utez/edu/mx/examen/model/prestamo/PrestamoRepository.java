package utez.edu.mx.examen.model.prestamo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrestamoRepository extends JpaRepository<BeanPrestamo, Long> {

    long countByUsuarioIdAndEstadoIn(Long idUsuario, List<BeanPrestamo.EstadoPrestamo> estados);
}