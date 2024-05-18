package br.com.fiap.microsservicos.service;

import br.com.fiap.microsservicos.dto.MotoristaCadastroDto;
import br.com.fiap.microsservicos.dto.MotoristaExibicaoDto;
import br.com.fiap.microsservicos.model.Motorista;
import br.com.fiap.microsservicos.repository.MotoristaRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MotoristaService {

    @Autowired
    private MotoristaRepository motoristaRepository;

    public MotoristaExibicaoDto buscaMotoristaPorId(Long id) {
        return motoristaRepository.findById(id)
                .map(MotoristaExibicaoDto::new)
                .orElseThrow(() -> new RuntimeException("Motorista não Encontrado!"));
    }

    public MotoristaExibicaoDto cadastrar(MotoristaCadastroDto motoristaCadastroDto) {
        Motorista motorista = new Motorista();
        BeanUtils.copyProperties(motoristaCadastroDto, motorista);

        return new MotoristaExibicaoDto(motoristaRepository.save(motorista));
    }
}
