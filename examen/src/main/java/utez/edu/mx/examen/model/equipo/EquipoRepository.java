package utez.edu.mx.examen.model.equipo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EquipoRepository extends JpaRepository<BeanEquipo, Long> {

    List<BeanEquipo> findByNombreContainingAndDisponibleTrue(String nombre);
}