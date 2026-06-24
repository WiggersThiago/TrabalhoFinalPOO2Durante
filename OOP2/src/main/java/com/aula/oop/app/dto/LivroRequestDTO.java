package com.aula.oop.app.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LivroRequestDTO {

    @NotBlank(message = "Cade a porra do titulo.")
    private String titulo;

    @NotBlank(message = "Coloca o autor desgraça.")
    private String autor;

    @NotBlank(message = "O seu merdinha o codigo do livro e obrigatorio.")
    private String codigo;

    @NotNull(message = "Tem que botar a porra do ano de publicação.")
    @Min(value = 1500, message = "Esse ano é invalido.") // Ano da prensa de Gutenberg
    private Integer anoPublicacao;

    @NotNull(message = "Esse livro foi de graça fio? Bota o preço ai.")
    @Positive(message = "O preço deve ser maior que zero.")
    private Double preco;
}