package br.com.fiap.gestaoderesiduos.dto;

import br.com.fiap.gestaoderesiduos.model.Motorista;

public record MotoristaExibicaoDto(
        Long id,
        String nome,
        String cnh
) {
    public MotoristaExibicaoDto(Motorista motorista) {
        this(
                motorista.getId(),
                motorista.getNome(),
                motorista.getCnh()
        );
    }
}
