package br.com.fiap.gestaoderesiduos.dto;

import br.com.fiap.gestaoderesiduos.model.Localizacao;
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
