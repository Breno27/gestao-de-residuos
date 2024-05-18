package br.com.fiap.microsservicos.dto;

import br.com.fiap.microsservicos.model.Motorista;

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
