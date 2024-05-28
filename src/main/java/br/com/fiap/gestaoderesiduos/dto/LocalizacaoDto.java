package br.com.fiap.gestaoderesiduos.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.Instant;

public record LocalizacaoDto(

        @NotNull(message = "A latitude é obrigatória")
        BigDecimal latitude,

        @NotNull(message = "A longitude é obrigatória")
        BigDecimal longitude,

        @NotNull(message = "A última localização é obrigatória")
        Instant ultimaLocalizacao
) {
}
