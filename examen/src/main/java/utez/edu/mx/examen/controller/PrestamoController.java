package utez.edu.mx.examen.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

import utez.edu.mx.examen.controller.dto.PrestamoDTO;
import utez.edu.mx.examen.model.prestamo.BeanPrestamo;
import utez.edu.mx.examen.model.equipo.BeanEquipo;
import utez.edu.mx.examen.service.PrestamoService;

@RestController
@RequestMapping("/api/prestamo")
@CrossOrigin({"*"})
public class PrestamoController {

    private PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping
    public BeanPrestamo solicitarPrestamo(@RequestBody PrestamoDTO data){
        return prestamoService.solicitarPrestamo(data);
    }

    @PutMapping("/aprobar/{id}")
    public BeanPrestamo aprobarPrestamo(@PathVariable Long id){
        return prestamoService.aprobarPrestamo(id);
    }

    @PutMapping("/devolver/{id}")
    public BeanPrestamo registrarDevolucion(@PathVariable Long id){
        return prestamoService.registrarDevolucion(id);
    }

    @PutMapping("/rechazar/{id}")
    public BeanPrestamo rechazarPrestamo(@PathVariable Long id){
        return prestamoService.rechazarPrestamo(id);
    }

    @GetMapping("/equipos")
    public List<BeanEquipo> buscarEquipos(@RequestParam String nombre){
        return prestamoService.buscarEquipoDisponiblePorNombre(nombre);
    }
}