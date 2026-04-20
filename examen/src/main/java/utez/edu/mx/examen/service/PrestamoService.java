package utez.edu.mx.examen.service;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

import utez.edu.mx.examen.controller.dto.PrestamoDTO;
import utez.edu.mx.examen.model.prestamo.BeanPrestamo;
import utez.edu.mx.examen.model.prestamo.PrestamoRepository;
import utez.edu.mx.examen.model.usuario.BeanUsuario;
import utez.edu.mx.examen.model.usuario.UsuarioRepository;
import utez.edu.mx.examen.model.equipo.BeanEquipo;
import utez.edu.mx.examen.model.equipo.EquipoRepository;

@Service
public class PrestamoService {

    private PrestamoRepository prestamoRepository;
    private UsuarioRepository usuarioRepository;
    private EquipoRepository equipoRepository;

    public PrestamoService(PrestamoRepository prestamoRepository,
                           UsuarioRepository usuarioRepository,
                           EquipoRepository equipoRepository) {
        this.prestamoRepository = prestamoRepository;
        this.usuarioRepository = usuarioRepository;
        this.equipoRepository = equipoRepository;
    }

    public BeanPrestamo solicitarPrestamo(PrestamoDTO dto){

        BeanUsuario usuario = usuarioRepository.findById(dto.getIdUsuario()).orElse(null);
        BeanEquipo equipo = equipoRepository.findById(dto.getIdEquipo()).orElse(null);

        BeanPrestamo prestamo = new BeanPrestamo();
        prestamo.setFechaSolicitud(LocalDate.now());
        prestamo.setUsuario(usuario);
        prestamo.setEquipo(equipo);

        if(usuario == null || !usuario.getActivo()){
            prestamo.setEstado(BeanPrestamo.EstadoPrestamo.RECHAZADO);
            return prestamoRepository.save(prestamo);
        }

        if(equipo == null || !equipo.getDisponible()){
            prestamo.setEstado(BeanPrestamo.EstadoPrestamo.RECHAZADO);
            return prestamoRepository.save(prestamo);
        }

        long activos = prestamoRepository.countByUsuarioIdAndEstadoIn(
                usuario.getId(),
                List.of(
                        BeanPrestamo.EstadoPrestamo.SOLICITADO,
                        BeanPrestamo.EstadoPrestamo.APROBADO
                )
        );

        if(activos >= 2){
            prestamo.setEstado(BeanPrestamo.EstadoPrestamo.RECHAZADO);
            return prestamoRepository.save(prestamo);
        }

        prestamo.setEstado(BeanPrestamo.EstadoPrestamo.SOLICITADO);
        return prestamoRepository.save(prestamo);
    }

    public BeanPrestamo aprobarPrestamo(Long idPrestamo){

        BeanPrestamo prestamo = prestamoRepository.findById(idPrestamo).orElse(null);

        if(prestamo == null || prestamo.getEstado() != BeanPrestamo.EstadoPrestamo.SOLICITADO){
            return prestamo;
        }

        prestamo.setEstado(BeanPrestamo.EstadoPrestamo.APROBADO);
        prestamo.getEquipo().setDisponible(false);

        equipoRepository.save(prestamo.getEquipo());
        return prestamoRepository.save(prestamo);
    }

    public BeanPrestamo registrarDevolucion(Long idPrestamo){

        BeanPrestamo prestamo = prestamoRepository.findById(idPrestamo).orElse(null);

        if(prestamo == null){
            return null;
        }

        prestamo.setEstado(BeanPrestamo.EstadoPrestamo.DEVUELTO);
        prestamo.setFechaDevolucion(LocalDate.now());

        prestamo.getEquipo().setDisponible(true);
        equipoRepository.save(prestamo.getEquipo());

        return prestamoRepository.save(prestamo);
    }

    public BeanPrestamo rechazarPrestamo(Long idPrestamo){

        BeanPrestamo prestamo = prestamoRepository.findById(idPrestamo).orElse(null);

        if(prestamo == null || prestamo.getEstado() != BeanPrestamo.EstadoPrestamo.SOLICITADO){
            return prestamo;
        }

        prestamo.setEstado(BeanPrestamo.EstadoPrestamo.RECHAZADO);
        return prestamoRepository.save(prestamo);
    }

    public List<BeanEquipo> buscarEquipoDisponiblePorNombre(String nombre){
        return equipoRepository.findByNombreContainingAndDisponibleTrue(nombre);
    }
}