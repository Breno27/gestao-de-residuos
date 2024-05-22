package br.com.fiap.microsservicos.dto;

import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record AgendamentoCadastroDto(
        Long id,

        @NotNull(message = "O dia do agendamento é obrigatório")
        LocalDate dia,

        @NotNull(message = "O recipiente de lixo é obrigatório")
        Long recipienteDeLixoId
) {
}

