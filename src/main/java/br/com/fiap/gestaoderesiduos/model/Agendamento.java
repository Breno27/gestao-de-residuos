package br.com.fiap.gestaoderesiduos.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "AGENDAMENTO")
public class Agendamento {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "SEQ_AGENDAMENTO"
    )
    @SequenceGenerator(
            name = "SEQ_AGENDAMENTO",
            sequenceName = "SEQ_AGENDAMENTO"
    )
    private Long id;

    private LocalDate dia;

    @ManyToOne
    @JoinColumn(name = "RECIPIENTE_DE_LIXO_ID", nullable = false)
    private RecipienteDeLixo recipienteDeLixo;

    public Long getId() {
        return id;
    }

    public LocalDate getDia() {
        return dia;
    }

    public void setDia(LocalDate dia) {
        this.dia = dia;
    }

    public RecipienteDeLixo getRecipienteDeLixo() {
        return recipienteDeLixo;
    }

    public void setRecipienteDeLixo(RecipienteDeLixo recipienteDeLixo) {
        this.recipienteDeLixo = recipienteDeLixo;
    }
}

