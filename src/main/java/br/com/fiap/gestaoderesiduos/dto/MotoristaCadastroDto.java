package br.com.fiap.gestaoderesiduos.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MotoristaCadastroDto(
        Long id,

        @NotBlank(message = "O nome do motorista é obrigatório!")
        String nome,

        @NotBlank(message = "A cnh do motorista é obrigatória!")
        @Size(min = 11, max = 11, message = "A cnh deve conter 11 dígitos")
        String cnh
) {
}
