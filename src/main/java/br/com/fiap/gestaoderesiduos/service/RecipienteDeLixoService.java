package br.com.fiap.gestaoderesiduos.service;

import br.com.fiap.gestaoderesiduos.dto.LocalizacaoDto;
import br.com.fiap.gestaoderesiduos.dto.RecipienteDeLixoCadastroDto;
import br.com.fiap.gestaoderesiduos.dto.RecipienteDeLixoExibicaoDto;
import br.com.fiap.gestaoderesiduos.model.Localizacao;
import br.com.fiap.gestaoderesiduos.model.RecipienteDeLixo;
import br.com.fiap.gestaoderesiduos.repository.RecipienteDeLixoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class RecipienteDeLixoService {

    @Autowired
    private final RecipienteDeLixoRepository recipienteDeLixoRepository;

    @Autowired
    private final NotificacaoService notificacaoService;

    public RecipienteDeLixoService(RecipienteDeLixoRepository recipienteDeLixoRepository, NotificacaoService notificacaoService) {
        this.recipienteDeLixoRepository = recipienteDeLixoRepository;
        this.notificacaoService = notificacaoService;
    }

    public RecipienteDeLixoExibicaoDto cadastrar(RecipienteDeLixoCadastroDto recipienteCadastroDto) {
        if (recipienteCadastroDto.capacidade().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("A capacidade do recipiente deve ser maior que zero.");
        }

        RecipienteDeLixo recipienteDeLixo = new RecipienteDeLixo();
        BeanUtils.copyProperties(recipienteCadastroDto, recipienteDeLixo);

        if (recipienteCadastroDto.localizacao() != null) {
            Localizacao localizacao = new Localizacao();
            BeanUtils.copyProperties(recipienteCadastroDto.localizacao(), localizacao);
            recipienteDeLixo.setLocalizacao(localizacao);
        }

        RecipienteDeLixo salvo = recipienteDeLixoRepository.save(recipienteDeLixo);

        notificacaoService.verificarCapacidadeRecipientes();

        return new RecipienteDeLixoExibicaoDto(salvo);
    }



    public RecipienteDeLixoExibicaoDto buscaRecipientePorId(Long id) {
        return recipienteDeLixoRepository.findById(id)
                .map(RecipienteDeLixoExibicaoDto::new)
                .orElseThrow(() -> new EntityNotFoundException("Recipiente de lixo não encontrado!"));
    }

    public RecipienteDeLixoExibicaoDto atualizar(RecipienteDeLixo recipienteDeLixo) {
        RecipienteDeLixo recipienteExistente = recipienteDeLixoRepository.findById(recipienteDeLixo.getId())
                .orElseThrow(() -> new EntityNotFoundException("Recipiente de lixo não encontrado!"));

        recipienteExistente.setCapacidade(recipienteDeLixo.getCapacidade());
        recipienteExistente.setNivelAtualLixo(recipienteDeLixo.getNivelAtualLixo());

        Localizacao localizacao = recipienteDeLixo.getLocalizacao();
        recipienteExistente.setLocalizacao(localizacao);

        RecipienteDeLixoExibicaoDto exibicaoDto = new RecipienteDeLixoExibicaoDto(recipienteDeLixoRepository.save(recipienteExistente));

        notificacaoService.verificarCapacidadeRecipientes();

        return exibicaoDto;
    }

    public void excluir(Long id) {
        RecipienteDeLixo recipienteExistente = recipienteDeLixoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Recipiente de lixo não encontrado!"));

        recipienteDeLixoRepository.delete(recipienteExistente);
    }
}
