package br.com.fiap.gestaoderesiduos.dto;

import br.com.fiap.gestaoderesiduos.model.Notificacao;

import java.time.LocalDateTime;

public record NotificacaoExibicaoDto(
        Long id,
        String mensagem,
        LocalDateTime data,
        RecipienteDeLixoExibicaoDto recipienteDeLixo
) {
    public NotificacaoExibicaoDto(Notificacao notificacao) {
        this(
                notificacao.getId(),
                notificacao.getMensagem(),
                notificacao.getData(),
                new RecipienteDeLixoExibicaoDto(notificacao.getRecipienteDeLixo())
        );
    }
}

