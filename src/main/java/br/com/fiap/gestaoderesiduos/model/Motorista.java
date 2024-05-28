package br.com.fiap.gestaoderesiduos.model;

import jakarta.persistence.*;

import java.util.Objects;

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
            sequenceName = "SEQ_MOTORISTA",
            allocationSize = 1
    )
    @Column(name = "MOTORISTA_ID")
    private Long id;
    private String nome;
    private String cnh;

    public Motorista() {
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCnh(String cnh) {
        this.cnh = cnh;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCnh() {
        return cnh;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Motorista motorista = (Motorista) o;
        return Objects.equals(id, motorista.id) && Objects.equals(nome, motorista.nome) && Objects.equals(cnh, motorista.cnh);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome, cnh);
    }
}
