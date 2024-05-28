package br.com.fiap.gestaoderesiduos.dto;

import br.com.fiap.gestaoderesiduos.model.Localizacao;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record RecipienteDeLixoCadastroDto(
        @NotNull(message = "A localização do recipiente é obrigatória")
        Localizacao localizacao,

        @NotNull(message = "A capacidade do recipiente é obrigatória")
        BigDecimal capacidade,

        @NotNull(message = "O nível atual de lixo no recipiente é obrigatório")
        BigDecimal nivelAtualLixo
) {
}

