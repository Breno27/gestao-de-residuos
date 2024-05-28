package br.com.fiap.gestaoderesiduos.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Objects;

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
            sequenceName = "SEQ_AGENDAMENTO",
            allocationSize = 1
    )
    @Column(name = "AGENDAMENTO_ID")
    private Long id;

    private LocalDate dia;

    @ManyToOne
    @JoinColumn(name = "RECIPIENTE_DE_LIXO_ID", nullable = false)
    private RecipienteDeLixo recipienteDeLixo;

    public Agendamento() {
    }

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Agendamento that = (Agendamento) o;
        return Objects.equals(id, that.id) && Objects.equals(dia, that.dia) && Objects.equals(recipienteDeLixo, that.recipienteDeLixo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, dia, recipienteDeLixo);
    }
}

