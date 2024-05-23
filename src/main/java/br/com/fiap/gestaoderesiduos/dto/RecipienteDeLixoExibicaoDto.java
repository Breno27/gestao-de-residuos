package br.com.fiap.gestaoderesiduos.dto;

import br.com.fiap.gestaoderesiduos.model.Localizacao;
import br.com.fiap.gestaoderesiduos.model.RecipienteDeLixo;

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

