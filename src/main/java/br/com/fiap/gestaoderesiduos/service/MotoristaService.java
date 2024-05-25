package br.com.fiap.gestaoderesiduos.service;

import br.com.fiap.gestaoderesiduos.dto.MotoristaCadastroDto;
import br.com.fiap.gestaoderesiduos.dto.MotoristaExibicaoDto;
import br.com.fiap.gestaoderesiduos.model.Motorista;
import br.com.fiap.gestaoderesiduos.repository.MotoristaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MotoristaService {

    @Autowired
    private final MotoristaRepository motoristaRepository;

    public MotoristaService(MotoristaRepository motoristaRepository) {
        this.motoristaRepository = motoristaRepository;
    }

    public MotoristaExibicaoDto cadastrar(MotoristaCadastroDto motoristaCadastroDto) {
        Motorista motorista = new Motorista();
        BeanUtils.copyProperties(motoristaCadastroDto, motorista);

        return new MotoristaExibicaoDto(motoristaRepository.save(motorista));
    }

    public MotoristaExibicaoDto buscaMotoristaPorId(Long id) {
        return motoristaRepository.findById(id)
                .map(MotoristaExibicaoDto::new)
                .orElseThrow(() -> new EntityNotFoundException("Motorista não Encontrado!"));
    }

    public MotoristaExibicaoDto atualizar(Motorista motorista) {
        Motorista motoristaExistente = motoristaRepository.findById(motorista.getId())
                .orElseThrow(() -> new EntityNotFoundException("Motorista não encontrado!"));

        BeanUtils.copyProperties(motorista, motoristaExistente);

        return new MotoristaExibicaoDto(motoristaRepository.save(motoristaExistente));
    }

    public void excluir(Long id) {
        Motorista motoristaExistente = motoristaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Motorista não encontrado!"));

        motoristaRepository.delete(motoristaExistente);
    }
}
