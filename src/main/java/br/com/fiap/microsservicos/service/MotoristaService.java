package br.com.fiap.microsservicos.service;

import br.com.fiap.microsservicos.dto.MotoristaCadastroDto;
import br.com.fiap.microsservicos.dto.MotoristaExibicaoDto;
import br.com.fiap.microsservicos.model.Motorista;
import br.com.fiap.microsservicos.repository.MotoristaRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MotoristaService {

    @Autowired
    private MotoristaRepository motoristaRepository;

    public MotoristaExibicaoDto cadastrar(MotoristaCadastroDto motoristaCadastroDto) {
        Motorista motorista = new Motorista();
        BeanUtils.copyProperties(motoristaCadastroDto, motorista);

        return new MotoristaExibicaoDto(motoristaRepository.save(motorista));
    }

    public MotoristaExibicaoDto buscaMotoristaPorId(Long id) {
        return motoristaRepository.findById(id)
                .map(MotoristaExibicaoDto::new)
                .orElseThrow(() -> new RuntimeException("Motorista não Encontrado!"));
    }

    public MotoristaExibicaoDto atualizar(Motorista motorista) {
        Motorista motoristaExistente = motoristaRepository.findById(motorista.getId())
                .orElseThrow(() -> new RuntimeException("motorista não encontrado"));

        return new MotoristaExibicaoDto(motoristaRepository.save(motoristaExistente));
    }

    public void excluir(Long id) {
        Motorista motoristaExistente = motoristaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("motorista não encontrado"));

        motoristaRepository.delete(motoristaExistente);

        if (motoristaRepository.existsById(id)) {
            throw new RuntimeException("Falha ao excluir o motorista com ID " + id);
        }
    }
}
