package br.com.fiap.microsservicos.service;

import br.com.fiap.microsservicos.dto.RecipienteDeLixoCadastroDto;
import br.com.fiap.microsservicos.dto.RecipienteDeLixoExibicaoDto;
import br.com.fiap.microsservicos.model.RecipienteDeLixo;
import br.com.fiap.microsservicos.repository.RecipienteDeLixoRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RecipienteDeLixoService {

    @Autowired
    private RecipienteDeLixoRepository recipienteDeLixoRepository;

    @Autowired
    private NotificacaoService notificacaoService;

    public RecipienteDeLixoExibicaoDto cadastrar(RecipienteDeLixoCadastroDto recipienteCadastroDto) {
        RecipienteDeLixo recipienteDeLixo = new RecipienteDeLixo();
        BeanUtils.copyProperties(recipienteCadastroDto, recipienteDeLixo);
        RecipienteDeLixoExibicaoDto exibicaoDto = new RecipienteDeLixoExibicaoDto(recipienteDeLixoRepository.save(recipienteDeLixo));

        notificacaoService.verificarCapacidadeRecipientes();

        return exibicaoDto;
    }

    public RecipienteDeLixoExibicaoDto buscaRecipientePorId(Long id) {
        return recipienteDeLixoRepository.findById(id)
                .map(RecipienteDeLixoExibicaoDto::new)
                .orElseThrow(() -> new RuntimeException("Recipiente de lixo não encontrado!"));
    }

    public RecipienteDeLixoExibicaoDto atualizar(RecipienteDeLixo recipienteDeLixo) {
        RecipienteDeLixo recipienteExistente = recipienteDeLixoRepository.findById(recipienteDeLixo.getId())
                .orElseThrow(() -> new RuntimeException("Recipiente de lixo não encontrado!"));

        recipienteExistente.setCapacidade(recipienteDeLixo.getCapacidade());
        recipienteExistente.setNivelAtualLixo(recipienteDeLixo.getNivelAtualLixo());
        RecipienteDeLixoExibicaoDto exibicaoDto = new RecipienteDeLixoExibicaoDto(recipienteDeLixoRepository.save(recipienteExistente));

        notificacaoService.verificarCapacidadeRecipientes();

        return exibicaoDto;
    }

    public void excluir(Long id) {
        RecipienteDeLixo recipienteExistente = recipienteDeLixoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recipiente de lixo não encontrado!"));

        recipienteDeLixoRepository.delete(recipienteExistente);

        if (recipienteDeLixoRepository.existsById(id)) {
            throw new RuntimeException("Falha ao excluir o recipiente de lixo com ID " + id);
        }
    }
}

