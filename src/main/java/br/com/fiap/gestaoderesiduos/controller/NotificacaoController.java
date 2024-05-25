package br.com.fiap.gestaoderesiduos.controller;

import br.com.fiap.gestaoderesiduos.dto.NotificacaoExibicaoDto;
import br.com.fiap.gestaoderesiduos.service.NotificacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/notificacao")
public class NotificacaoController {

    @Autowired
    private final NotificacaoService notificacaoService;

    public NotificacaoController(NotificacaoService notificacaoService) {
        this.notificacaoService = notificacaoService;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<NotificacaoExibicaoDto> listarNotificacoes() {
        return notificacaoService.listarNotificacoes();
    }

    @GetMapping("/recipiente/{recipienteDeLixoId}")
    @ResponseStatus(HttpStatus.OK)
    public List<NotificacaoExibicaoDto> listarNotificacoesPorRecipiente(@PathVariable Long recipienteDeLixoId) {
        return notificacaoService.listarNotificacoesPorRecipiente(recipienteDeLixoId);
    }
}

