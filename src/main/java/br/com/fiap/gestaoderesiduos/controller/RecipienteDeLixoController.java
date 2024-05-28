package br.com.fiap.gestaoderesiduos.controller;

import br.com.fiap.gestaoderesiduos.dto.LocalizacaoDto;
import br.com.fiap.gestaoderesiduos.dto.RecipienteDeLixoCadastroDto;
import br.com.fiap.gestaoderesiduos.dto.RecipienteDeLixoExibicaoDto;
import br.com.fiap.gestaoderesiduos.model.Localizacao;
import br.com.fiap.gestaoderesiduos.model.RecipienteDeLixo;
import br.com.fiap.gestaoderesiduos.service.RecipienteDeLixoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("api/recipiente")
public class RecipienteDeLixoController {

    @Autowired
    private final RecipienteDeLixoService service;

    public RecipienteDeLixoController(RecipienteDeLixoService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RecipienteDeLixoExibicaoDto cadastrar(@RequestBody @Valid RecipienteDeLixoCadastroDto recipienteCadastroDto) {

        Instant ultimaLocalizacao = Instant.parse(recipienteCadastroDto.localizacao().getUltimaLocalizacao().toString());

        Localizacao localizacao = new Localizacao(
                recipienteCadastroDto.localizacao().getLatitude(),
                recipienteCadastroDto.localizacao().getLongitude(),
                ultimaLocalizacao
        );

        RecipienteDeLixoCadastroDto novoRecipienteCadastroDto = new RecipienteDeLixoCadastroDto(
                localizacao,
                recipienteCadastroDto.capacidade(),
                recipienteCadastroDto.nivelAtualLixo()
        );

        return service.cadastrar(novoRecipienteCadastroDto);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public RecipienteDeLixoExibicaoDto buscaPorId(@PathVariable Long id) {
        return service.buscaRecipientePorId(id);
    }

    @PutMapping
    @ResponseStatus(HttpStatus.OK)
    public RecipienteDeLixoExibicaoDto atualizar(@RequestBody RecipienteDeLixo recipienteDeLixo) {
        return service.atualizar(recipienteDeLixo);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        service.excluir(id);
    }
}

