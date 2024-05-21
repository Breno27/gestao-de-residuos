package br.com.fiap.microsservicos.dto;

import br.com.fiap.microsservicos.model.Localizacao;
import jakarta.persistence.Embedded;
import jakarta.validation.constraints.NotBlank;

public record CaminhaoCadastroDto(
        Long id,

        @NotBlank(message = "A placa do caminhão é obrigatória")
        String placa,

        @NotBlank(message = "O modelo do caminhão é obrigatório")
        String modelo,
        Localizacao localizacao
) {
}
