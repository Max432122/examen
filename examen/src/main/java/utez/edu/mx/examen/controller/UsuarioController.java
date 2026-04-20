package utez.edu.mx.examen.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import utez.edu.mx.examen.model.usuario.BeanUsuario;
import utez.edu.mx.examen.model.usuario.UsuarioRepository;

@RestController
@RequestMapping("/api/usuario")
@CrossOrigin({"*"})
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;

    public UsuarioController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @PostMapping
    public BeanUsuario crear(@RequestBody BeanUsuario usuario){
        return usuarioRepository.save(usuario);
    }

    @GetMapping
    public List<BeanUsuario> listar(){
        return usuarioRepository.findAll();
    }
}