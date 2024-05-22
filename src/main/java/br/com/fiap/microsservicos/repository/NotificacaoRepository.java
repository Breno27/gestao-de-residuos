package br.com.fiap.microsservicos.repository;

import br.com.fiap.microsservicos.model.Notificacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificacaoRepository extends JpaRepository<Notificacao, Long> {
    List<Notificacao> findByRecipienteDeLixoId(Long recipienteDeLixoId);
}

