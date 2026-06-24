package com.aula.oop.app.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "tb_livros")
public class Livro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // O H2 gera o ID automático agora
    private Long id;

    private String titulo;
    private String autor;

    @Column(unique = true, nullable = false) // Garante no banco que o código é único
    private String codigo;

    private Integer anoPublicacao;
    private Double preco;
}