package br.com.fiap.gestaoderesiduos.model;


import jakarta.persistence.*;

import java.util.Objects;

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
            sequenceName = "SEQ_CAMINHAO",
            allocationSize = 1
    )
    @Column(name = "CAMINHAO_ID")
    private Long id;
    private String placa;
    private String modelo;

    @Embedded
    private Localizacao localizacao;

    @ManyToOne
    @JoinColumn(name = "MOTORISTA_ID")
    private Motorista motorista;

    public Caminhao() {
    }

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

    public Motorista getMotorista() {
        return motorista;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setLocalizacao(Localizacao localizacao) {
        this.localizacao = localizacao;
    }

    public void setMotorista(Motorista motorista) {
        this.motorista = motorista;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Caminhao caminhao = (Caminhao) o;
        return Objects.equals(id, caminhao.id) && Objects.equals(placa, caminhao.placa) && Objects.equals(modelo, caminhao.modelo) && Objects.equals(localizacao, caminhao.localizacao) && Objects.equals(motorista, caminhao.motorista);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, placa, modelo, localizacao, motorista);
    }
}
