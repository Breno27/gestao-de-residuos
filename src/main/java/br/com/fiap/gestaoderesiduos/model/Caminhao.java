package br.com.fiap.gestaoderesiduos.model;


import jakarta.persistence.*;

@Entity
@Table(name = "CAMINHAO")
public class Caminhao {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "SEQ_CAMINHAO"
    )
    @SequenceGenerator(
            name = "SEQ_CAMINHAO",
            sequenceName = "SEQ_CAMINHAO"
    )
    private Long id;
    private String placa;
    private String modelo;

    @Embedded
    private Localizacao localizacao;

    @ManyToOne
    private Motorista motorista;

    public Long getId() {
        return id;
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public Localizacao getLocalizacao() {
        return localizacao;
    }
}
