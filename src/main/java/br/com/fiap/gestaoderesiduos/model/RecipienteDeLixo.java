package br.com.fiap.gestaoderesiduos.model;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "RECIPIENTE_DE_LIXO")
public class RecipienteDeLixo {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "SEQ_RECIPIENTE_DE_LIXO"
    )
    @SequenceGenerator(
            name = "SEQ_RECIPIENTE_DE_LIXO",
            sequenceName = "SEQ_RECIPIENTE_DE_LIXO"
    )
    private Long id;

    @Embedded
    private Localizacao localizacao;

    private Double capacidade;
    private Double nivelAtualLixo;

    public RecipienteDeLixo() {
    }

    public void setLocalizacao(Localizacao localizacao) {
        this.localizacao = localizacao;
    }

    public Long getId() {
        return id;
    }

    public Localizacao getLocalizacao() {
        return localizacao;
    }

    public Double getCapacidade() {
        return capacidade;
    }

    public Double getNivelAtualLixo() {
        return nivelAtualLixo;
    }

    public void setCapacidade(Double capacidade) {
        this.capacidade = capacidade;
    }

    public void setNivelAtualLixo(Double nivelAtualLixo) {
        this.nivelAtualLixo = nivelAtualLixo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        RecipienteDeLixo that = (RecipienteDeLixo) o;
        return Objects.equals(id, that.id) && Objects.equals(localizacao, that.localizacao) && Objects.equals(capacidade, that.capacidade) && Objects.equals(nivelAtualLixo, that.nivelAtualLixo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, localizacao, capacidade, nivelAtualLixo);
    }
}

