package br.com.fiap.gestaoderesiduos.model;

import jakarta.persistence.*;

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
}

