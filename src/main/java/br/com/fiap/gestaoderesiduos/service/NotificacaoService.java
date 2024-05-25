package br.com.fiap.gestaoderesiduos.service;

import br.com.fiap.gestaoderesiduos.dto.NotificacaoExibicaoDto;
import br.com.fiap.gestaoderesiduos.model.Notificacao;
import br.com.fiap.gestaoderesiduos.model.RecipienteDeLixo;
import br.com.fiap.gestaoderesiduos.repository.NotificacaoRepository;
import br.com.fiap.gestaoderesiduos.repository.RecipienteDeLixoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificacaoService {

    @Autowired
    private final NotificacaoRepository notificacaoRepository;

    @Autowired
    private final RecipienteDeLixoRepository recipienteDeLixoRepository;

    public NotificacaoService(NotificacaoRepository notificacaoRepository, RecipienteDeLixoRepository recipienteDeLixoRepository) {
        this.notificacaoRepository = notificacaoRepository;
        this.recipienteDeLixoRepository = recipienteDeLixoRepository;
    }

    public void verificarCapacidadeRecipientes() {
        List<RecipienteDeLixo> recipientes = recipienteDeLixoRepository.findAll();
        for (RecipienteDeLixo recipiente : recipientes) {
            BigDecimal percentualAtual = recipiente.getNivelAtualLixo()
                    .divide(recipiente.getCapacidade(), 2, RoundingMode.HALF_UP)
                    .multiply(BigDecimal.valueOf(100));
            if (percentualAtual.doubleValue() >= 70) {
                criarNotificacao(recipiente);
            }
        }
    }

    private void criarNotificacao(RecipienteDeLixo recipienteDeLixo) {
        Notificacao notificacao = new Notificacao();
        notificacao.setMensagem("O recipiente de lixo " + recipienteDeLixo.getId() + " atingiu 70% da capacidade.");
        notificacao.setData(LocalDateTime.now());
        notificacao.setRecipienteDeLixo(recipienteDeLixo);
        notificacaoRepository.save(notificacao);
    }

    public List<NotificacaoExibicaoDto> listarNotificacoes() {
        return notificacaoRepository.findAll().stream()
                .map(NotificacaoExibicaoDto::new)
                .collect(Collectors.toList());
    }

    public List<NotificacaoExibicaoDto> listarNotificacoesPorRecipiente(Long recipienteDeLixoId) {
        return notificacaoRepository.findByRecipienteDeLixoId(recipienteDeLixoId).stream()
                .map(NotificacaoExibicaoDto::new)
                .collect(Collectors.toList());
    }
}
