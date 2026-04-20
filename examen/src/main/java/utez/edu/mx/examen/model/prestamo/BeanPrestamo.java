package utez.edu.mx.examen.model.prestamo;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

import utez.edu.mx.examen.model.usuario.BeanUsuario;
import utez.edu.mx.examen.model.equipo.BeanEquipo;

@Entity
@Table(name = "prestamo")
@Getter
@Setter
@NoArgsConstructor
public class BeanPrestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fechaSolicitud;
    private LocalDate fechaDevolucion;

    @Enumerated(EnumType.STRING)
    private EstadoPrestamo estado;

    @ManyToOne
    @JoinColumn(name = "id_usuario")
    private BeanUsuario usuario;

    @ManyToOne
    @JoinColumn(name = "id_equipo")
    private BeanEquipo equipo;

    public enum EstadoPrestamo {
        SOLICITADO,
        APROBADO,
        RECHAZADO,
        DEVUELTO
    }
}