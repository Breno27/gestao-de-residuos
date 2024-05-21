package br.com.fiap.microsservicos.dto;

import br.com.fiap.microsservicos.model.Caminhao;
import br.com.fiap.microsservicos.model.Localizacao;
import jakarta.persistence.Embedded;

public record CaminhaoExibicaoDto(
        Long id,
        String placa,
        String modelo,
        Localizacao localizacao
) {
    public CaminhaoExibicaoDto(Caminhao caminhao) {
        this(
                caminhao.getId(),
                caminhao.getPlaca(),
                caminhao.getModelo(),
                caminhao.getLocalizacao()
        );
    }
}
