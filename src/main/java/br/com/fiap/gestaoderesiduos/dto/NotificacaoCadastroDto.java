package br.com.fiap.gestaoderesiduos.dto;

import java.time.LocalDateTime;

public record NotificacaoCadastroDto(
        Long id,
        String mensagem,
        LocalDateTime data,
        Long recipienteDeLixoId
) {
}

