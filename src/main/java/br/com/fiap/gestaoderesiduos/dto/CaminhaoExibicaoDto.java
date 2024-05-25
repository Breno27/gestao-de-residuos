package br.com.fiap.gestaoderesiduos.dto;

import br.com.fiap.gestaoderesiduos.model.Caminhao;
import br.com.fiap.gestaoderesiduos.model.Localizacao;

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
