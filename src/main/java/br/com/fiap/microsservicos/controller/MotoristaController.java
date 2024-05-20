package br.com.fiap.microsservicos.controller;

import br.com.fiap.microsservicos.model.Motorista;
import br.com.fiap.microsservicos.service.MotoristaService;
import br.com.fiap.microsservicos.dto.MotoristaExibicaoDto;
import br.com.fiap.microsservicos.dto.MotoristaCadastroDto;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/motorista")
public class MotoristaController {

    @Autowired
    private MotoristaService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MotoristaExibicaoDto cadastrar(@RequestBody @Valid MotoristaCadastroDto motoristaCadastroDto) {
        return service.cadastrar(motoristaCadastroDto);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public MotoristaExibicaoDto buscarPorId(@PathVariable Long id) {
        return service.buscaMotoristaPorId(id);
    }

    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    public MotoristaExibicaoDto atualizar(@RequestBody Motorista motorista) {
        return service.atualizar(motorista);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }

}
