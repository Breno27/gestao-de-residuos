package br.com.fiap.microsservicos.controller;

import br.com.fiap.microsservicos.dto.NotificacaoExibicaoDto;
import br.com.fiap.microsservicos.service.NotificacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/notificacao")
public class NotificacaoController {

    @Autowired
    private NotificacaoService notificacaoService;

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

