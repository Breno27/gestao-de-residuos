package br.com.fiap.microsservicos.service;

import br.com.fiap.microsservicos.dto.AgendamentoCadastroDto;
import br.com.fiap.microsservicos.dto.AgendamentoExibicaoDto;
import br.com.fiap.microsservicos.model.Agendamento;
import br.com.fiap.microsservicos.model.RecipienteDeLixo;
import br.com.fiap.microsservicos.repository.AgendamentoRepository;
import br.com.fiap.microsservicos.repository.RecipienteDeLixoRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AgendamentoService {

    @Autowired
    private AgendamentoRepository agendamentoRepository;

    @Autowired
    private RecipienteDeLixoRepository recipienteDeLixoRepository;

    public AgendamentoExibicaoDto cadastrar(AgendamentoCadastroDto agendamentoCadastroDto) {
        Agendamento agendamento = new Agendamento();
        BeanUtils.copyProperties(agendamentoCadastroDto, agendamento);

        RecipienteDeLixo recipienteDeLixo = recipienteDeLixoRepository.findById(agendamentoCadastroDto.recipienteDeLixoId())
                .orElseThrow(() -> new RuntimeException("Recipiente de lixo não encontrado!"));

        agendamento.setRecipienteDeLixo(recipienteDeLixo);

        return new AgendamentoExibicaoDto(agendamentoRepository.save(agendamento));
    }

    public AgendamentoExibicaoDto buscaAgendamentoPorId(Long id) {
        return agendamentoRepository.findById(id)
                .map(AgendamentoExibicaoDto::new)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado!"));
    }

    public AgendamentoExibicaoDto atualizar(Agendamento agendamento) {
        Agendamento agendamentoExistente = agendamentoRepository.findById(agendamento.getId())
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado!"));

        agendamentoExistente.setDia(agendamento.getDia());
        agendamentoExistente.setRecipienteDeLixo(agendamento.getRecipienteDeLixo());

        return new AgendamentoExibicaoDto(agendamentoRepository.save(agendamentoExistente));
    }

    public void excluir(Long id) {
        Agendamento agendamentoExistente = agendamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado!"));

        agendamentoRepository.delete(agendamentoExistente);

        if (agendamentoRepository.existsById(id)) {
            throw new RuntimeException("Falha ao excluir o agendamento com ID " + id);
        }
    }
}

