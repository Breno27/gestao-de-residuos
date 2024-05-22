package br.com.fiap.microsservicos.dto;

import br.com.fiap.microsservicos.model.Agendamento;

import java.time.LocalDate;

public record AgendamentoExibicaoDto(
        Long id,
        LocalDate dia,
        RecipienteDeLixoExibicaoDto recipienteDeLixo
) {
    public AgendamentoExibicaoDto(Agendamento agendamento) {
        this(
                agendamento.getId(),
                agendamento.getDia(),
                new RecipienteDeLixoExibicaoDto(agendamento.getRecipienteDeLixo())
        );
    }
}

