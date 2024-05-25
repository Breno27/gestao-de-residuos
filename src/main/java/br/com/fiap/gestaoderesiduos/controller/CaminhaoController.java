package br.com.fiap.gestaoderesiduos.controller;

import br.com.fiap.gestaoderesiduos.dto.CaminhaoCadastroDto;
import br.com.fiap.gestaoderesiduos.dto.CaminhaoExibicaoDto;
import br.com.fiap.gestaoderesiduos.model.Caminhao;
import br.com.fiap.gestaoderesiduos.service.CaminhaoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/caminhao")
public class CaminhaoController {

    @Autowired
    private final CaminhaoService service;

    public CaminhaoController(CaminhaoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CaminhaoExibicaoDto cadastrar(@RequestBody @Valid CaminhaoCadastroDto caminhaoCadastroDto) {
        return service.cadastrar(caminhaoCadastroDto);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CaminhaoExibicaoDto buscaPorId(@PathVariable Long id) {
        return service.buscaCaminhaoPorId(id);
    }

    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    public CaminhaoExibicaoDto atualizar(@RequestBody Caminhao caminhao) {
        return service.atualizar(caminhao);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}
