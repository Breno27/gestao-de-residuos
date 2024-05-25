package br.com.fiap.gestaoderesiduos.controller;

import br.com.fiap.gestaoderesiduos.dto.AgendamentoCadastroDto;
import br.com.fiap.gestaoderesiduos.dto.AgendamentoExibicaoDto;
import br.com.fiap.gestaoderesiduos.model.Agendamento;
import br.com.fiap.gestaoderesiduos.service.AgendamentoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/agendamento")
public class AgendamentoController {

    @Autowired
    private final AgendamentoService service;

    public AgendamentoController(AgendamentoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgendamentoExibicaoDto cadastrar(@RequestBody @Valid AgendamentoCadastroDto agendamentoCadastroDto) {
        return service.cadastrar(agendamentoCadastroDto);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public AgendamentoExibicaoDto buscaPorId(@PathVariable Long id) {
        return service.buscaAgendamentoPorId(id);
    }

    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    public AgendamentoExibicaoDto atualizar(@RequestBody Agendamento agendamento) {
        return service.atualizar(agendamento);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}

