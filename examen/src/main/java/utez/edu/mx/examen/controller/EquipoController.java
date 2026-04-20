package utez.edu.mx.examen.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import utez.edu.mx.examen.model.equipo.BeanEquipo;
import utez.edu.mx.examen.model.equipo.EquipoRepository;

@RestController
@RequestMapping("/api/equipo")
@CrossOrigin({"*"})
public class EquipoController {

    private final EquipoRepository equipoRepository;

    public EquipoController(EquipoRepository equipoRepository) {
        this.equipoRepository = equipoRepository;
    }

    @PostMapping
    public BeanEquipo crear(@RequestBody BeanEquipo equipo){
        return equipoRepository.save(equipo);
    }

    @GetMapping
    public List<BeanEquipo> listar(){
        return equipoRepository.findAll();
    }
}