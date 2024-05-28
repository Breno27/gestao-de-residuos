package br.com.fiap.gestaoderesiduos.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "NOTIFICACAO")
public class Notificacao {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "SEQ_NOTIFICACAO"
    )
    @SequenceGenerator(
            name = "SEQ_NOTIFICACAO",
            sequenceName = "SEQ_NOTIFICACAO",
            allocationSize = 1
    )
    @Column(name = "NOTIFICACAO_ID")
    private Long id;

    private String mensagem;
    private LocalDateTime data;

    @ManyToOne
    @JoinColumn(name = "RECIPIENTE_DE_LIXO_ID", nullable = false)
    private RecipienteDeLixo recipienteDeLixo;

    public Notificacao() {
    }

    public Long getId() {
        return id;
    }

    public String getMensagem() {
        return mensagem;
    }

    public void setMensagem(String mensagem) {
        this.mensagem = mensagem;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }

    public RecipienteDeLixo getRecipienteDeLixo() {
        return recipienteDeLixo;
    }

    public void setRecipienteDeLixo(RecipienteDeLixo recipienteDeLixo) {
        this.recipienteDeLixo = recipienteDeLixo;
    }
}

