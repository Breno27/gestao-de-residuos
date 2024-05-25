package br.com.fiap.gestaoderesiduos.dto;

import br.com.fiap.gestaoderesiduos.model.Localizacao;
import br.com.fiap.gestaoderesiduos.model.RecipienteDeLixo;

import java.math.BigDecimal;

public record RecipienteDeLixoExibicaoDto(
        Long id,
        Localizacao localizacao,
        BigDecimal capacidade,
        BigDecimal nivelAtualLixo
) {
    public RecipienteDeLixoExibicaoDto(RecipienteDeLixo recipienteDeLixo) {
        this(
                recipienteDeLixo.getId(),
                recipienteDeLixo.getLocalizacao(),
                recipienteDeLixo.getCapacidade(),
                recipienteDeLixo.getNivelAtualLixo()
        );
    }
}

