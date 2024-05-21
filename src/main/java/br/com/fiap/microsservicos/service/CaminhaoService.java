package br.com.fiap.microsservicos.service;

import br.com.fiap.microsservicos.dto.CaminhaoCadastroDto;
import br.com.fiap.microsservicos.dto.CaminhaoExibicaoDto;
import br.com.fiap.microsservicos.model.Caminhao;
import br.com.fiap.microsservicos.repository.CaminhaoRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CaminhaoService {

    @Autowired
    private CaminhaoRepository caminhaoRepository;

    public CaminhaoExibicaoDto cadastrar(CaminhaoCadastroDto caminhaoCadastroDto) {
        Caminhao caminhao = new Caminhao();
        BeanUtils.copyProperties(caminhaoCadastroDto, caminhao);

        return new CaminhaoExibicaoDto(caminhaoRepository.save(caminhao));
    }

    public CaminhaoExibicaoDto buscaCaminhaoPorId(Long id) {
        return caminhaoRepository.findById(id)
                .map(CaminhaoExibicaoDto::new)
                .orElseThrow(() -> new RuntimeException("Caminhão não encontrado!"));
    }

    public CaminhaoExibicaoDto atualizar(Caminhao caminhao) {
        Caminhao caminhaoExistente = caminhaoRepository.findById(caminhao.getId())
                .orElseThrow(() -> new RuntimeException("Caminhão não encontrado!"));

        return new CaminhaoExibicaoDto(caminhaoRepository.save(caminhaoExistente));
    }

    public void excluir(Long id) {
        Caminhao caminhaoExistente = caminhaoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Caminhão não encontrado!"));

        caminhaoRepository.delete(caminhaoExistente);

        if (caminhaoRepository.existsById(id)) {
            throw new RuntimeException("Falha ao excluir o caminhão com ID " + id);
        }
    }
}
