package br.com.fiap.microsservicos.dto;

import java.time.LocalDateTime;

public record NotificacaoCadastroDto(
        Long id,
        String mensagem,
        LocalDateTime data,
        Long recipienteDeLixoId
) {
}

