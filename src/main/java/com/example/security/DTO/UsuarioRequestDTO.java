package com.example.security.DTO;

import com.example.security.entities.enums.Role;
import lombok.Data;

@Data
public class UsuarioRequestDTO {

    private String nome;
    private String email;
    private String senha;
}
