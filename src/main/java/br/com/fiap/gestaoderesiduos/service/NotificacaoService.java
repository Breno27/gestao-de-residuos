package br.com.fiap.gestaoderesiduos.service;

import br.com.fiap.gestaoderesiduos.dto.NotificacaoExibicaoDto;
import br.com.fiap.gestaoderesiduos.model.Notificacao;
import br.com.fiap.gestaoderesiduos.model.RecipienteDeLixo;
import br.com.fiap.gestaoderesiduos.repository.NotificacaoRepository;
import br.com.fiap.gestaoderesiduos.repository.RecipienteDeLixoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NotificacaoService {

    @Autowired
    private NotificacaoRepository notificacaoRepository;

    @Autowired
    private RecipienteDeLixoRepository recipienteDeLixoRepository;

    public void verificarCapacidadeRecipientes() {
        List<RecipienteDeLixo> recipientes = recipienteDeLixoRepository.findAll();
        for (RecipienteDeLixo recipiente : recipientes) {
            double percentualAtual = (recipiente.getNivelAtualLixo() / recipiente.getCapacidade()) * 100;
            if (percentualAtual >= 70) {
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
