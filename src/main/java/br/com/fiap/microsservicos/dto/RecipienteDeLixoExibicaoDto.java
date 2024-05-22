package br.com.fiap.microsservicos.dto;

import br.com.fiap.microsservicos.model.Localizacao;
import br.com.fiap.microsservicos.model.RecipienteDeLixo;

public record RecipienteDeLixoExibicaoDto(
        Long id,
        Localizacao localizacao,
        Double capacidade,
        Double nivelAtualLixo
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

