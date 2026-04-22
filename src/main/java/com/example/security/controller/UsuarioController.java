package com.example.security.controller;

import com.example.security.DTO.UsuarioRequestDTO;
import com.example.security.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class UsuarioController {


    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/admin")
    public String admin() {
        return "Acesso ADMIN";
    }

    @PostMapping("/users")
    public ResponseEntity criarUsuario(@RequestBody UsuarioRequestDTO dto){
        return ResponseEntity.ok(usuarioService.criarUsuario(dto));
    }
}
