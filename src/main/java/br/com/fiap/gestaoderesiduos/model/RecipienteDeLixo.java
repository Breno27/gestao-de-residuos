package br.com.fiap.gestaoderesiduos.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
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
            sequenceName = "SEQ_RECIPIENTE_DE_LIXO",
            allocationSize = 1
    )
    @Column(name = "RECIPIENTE_DE_LIXO_ID")
    private Long id;

    @Embedded
    private Localizacao localizacao;

    @Column(precision = 10, scale = 2)
    private BigDecimal capacidade;

    @Column(name = "NIVEL_ATUAL_LIXO", precision = 10, scale = 2)
    private BigDecimal nivelAtualLixo;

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

    public BigDecimal getCapacidade() {
        return capacidade;
    }

    public BigDecimal getNivelAtualLixo() {
        return nivelAtualLixo;
    }

    public void setCapacidade(BigDecimal capacidade) {
        this.capacidade = capacidade;
    }

    public void setNivelAtualLixo(BigDecimal nivelAtualLixo) {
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

