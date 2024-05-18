package br.com.fiap.microsservicos.model;

import jakarta.persistence.*;

@Entity
@Table(name = "MOTORISTA")
public class Motorista {

    @Id
    @GeneratedValue(
            strategy = GenerationType.SEQUENCE,
            generator = "SEQ_MOTORISTA"
    )
    @SequenceGenerator(
            name = "SEQ_MOTORISTA",
            sequenceName = "SEQ_MOTORISTA"
    )
    private Long id;
    private String nome;
    private String cnh;

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCnh() {
        return cnh;
    }
}
