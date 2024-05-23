package br.com.fiap.gestaoderesiduos.dto;

import br.com.fiap.gestaoderesiduos.model.Localizacao;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RecipienteDeLixoCadastroDto(
        Long id,

        @NotBlank(message = "A localização do recipiente é obrigatória")
        Localizacao localizacao,

        @NotNull(message = "A capacidade do recipiente é obrigatória")
        Double capacidade,

        @NotNull(message = "O nível atual de lixo no recipiente é obrigatório")
        Double nivelAtualLixo
) {
}

