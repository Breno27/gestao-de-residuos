package br.com.fiap.gestaoderesiduos.service;

import br.com.fiap.gestaoderesiduos.dto.CaminhaoCadastroDto;
import br.com.fiap.gestaoderesiduos.dto.CaminhaoExibicaoDto;
import br.com.fiap.gestaoderesiduos.model.Caminhao;
import br.com.fiap.gestaoderesiduos.repository.CaminhaoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CaminhaoService {

    @Autowired
    private final CaminhaoRepository caminhaoRepository;

    public CaminhaoService(CaminhaoRepository caminhaoRepository) {
        this.caminhaoRepository = caminhaoRepository;
    }

    public CaminhaoExibicaoDto cadastrar(CaminhaoCadastroDto caminhaoCadastroDto) {
        Caminhao caminhao = new Caminhao();
        BeanUtils.copyProperties(caminhaoCadastroDto, caminhao);

        return new CaminhaoExibicaoDto(caminhaoRepository.save(caminhao));
    }

    public CaminhaoExibicaoDto buscaCaminhaoPorId(Long id) {
        return caminhaoRepository.findById(id)
                .map(CaminhaoExibicaoDto::new)
                .orElseThrow(() -> new EntityNotFoundException("Caminhão não encontrado!"));
    }

    public CaminhaoExibicaoDto atualizar(Caminhao caminhao) {
        Caminhao caminhaoExistente = caminhaoRepository.findById(caminhao.getId())
                .orElseThrow(() -> new EntityNotFoundException("Caminhão não encontrado!"));

        BeanUtils.copyProperties(caminhao, caminhaoExistente);

        return new CaminhaoExibicaoDto(caminhaoRepository.save(caminhaoExistente));
    }

    public void excluir(Long id) {
        Caminhao caminhaoExistente = caminhaoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Caminhão não encontrado!"));

        caminhaoRepository.delete(caminhaoExistente);
    }
}
