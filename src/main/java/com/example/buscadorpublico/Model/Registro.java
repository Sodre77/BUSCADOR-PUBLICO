package com.example.buscadorpublico.Model;
import com.example.buscadorpublico.Model.Registro;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Registro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String cpf;
    private String fonte;
    private String informacaoAdicional;
}