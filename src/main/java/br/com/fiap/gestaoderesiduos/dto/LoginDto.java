package br.com.fiap.gestaoderesiduos.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginDto(

        @NotBlank(message = "O e-mail do usuário é obrigatório!")
        @Email(message = "O e-mail não é inválido!")
        String email,

        @NotBlank(message = "O e-mail do usuário é obrigatório!")
        @Size(min = 6, max = 20, message = "A senha deve conter de 6 à 20 caracteres.")
        String senha
) {
}
