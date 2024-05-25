package br.com.fiap.gestaoderesiduos.service;

import br.com.fiap.gestaoderesiduos.dto.AgendamentoCadastroDto;
import br.com.fiap.gestaoderesiduos.dto.AgendamentoExibicaoDto;
import br.com.fiap.gestaoderesiduos.model.Agendamento;
import br.com.fiap.gestaoderesiduos.model.RecipienteDeLixo;
import br.com.fiap.gestaoderesiduos.repository.AgendamentoRepository;
import br.com.fiap.gestaoderesiduos.repository.RecipienteDeLixoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AgendamentoService {

    @Autowired
    private final AgendamentoRepository agendamentoRepository;

    @Autowired
    private final RecipienteDeLixoRepository recipienteDeLixoRepository;

    public AgendamentoService(AgendamentoRepository agendamentoRepository, RecipienteDeLixoRepository recipienteDeLixoRepository) {
        this.agendamentoRepository = agendamentoRepository;
        this.recipienteDeLixoRepository = recipienteDeLixoRepository;
    }

    public AgendamentoExibicaoDto cadastrar(AgendamentoCadastroDto agendamentoCadastroDto) {
        Agendamento agendamento = new Agendamento();
        BeanUtils.copyProperties(agendamentoCadastroDto, agendamento);

        RecipienteDeLixo recipienteDeLixo = recipienteDeLixoRepository.findById(agendamentoCadastroDto.recipienteDeLixoId())
                .orElseThrow(() -> new EntityNotFoundException("Recipiente de lixo não encontrado!"));

        agendamento.setRecipienteDeLixo(recipienteDeLixo);

        return new AgendamentoExibicaoDto(agendamentoRepository.save(agendamento));
    }

    public AgendamentoExibicaoDto buscaAgendamentoPorId(Long id) {
        return agendamentoRepository.findById(id)
                .map(AgendamentoExibicaoDto::new)
                .orElseThrow(() -> new EntityNotFoundException("Agendamento não encontrado!"));
    }

    public AgendamentoExibicaoDto atualizar(Agendamento agendamento) {
        Agendamento agendamentoExistente = agendamentoRepository.findById(agendamento.getId())
                .orElseThrow(() -> new EntityNotFoundException("Agendamento não encontrado!"));

        agendamentoExistente.setDia(agendamento.getDia());
        agendamentoExistente.setRecipienteDeLixo(agendamento.getRecipienteDeLixo());

        return new AgendamentoExibicaoDto(agendamentoRepository.save(agendamentoExistente));
    }

    public void excluir(Long id) {
        Agendamento agendamentoExistente = agendamentoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agendamento não encontrado!"));

        agendamentoRepository.delete(agendamentoExistente);
    }
}
