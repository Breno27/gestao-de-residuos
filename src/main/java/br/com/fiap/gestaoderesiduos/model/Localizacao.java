package br.com.fiap.gestaoderesiduos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.time.Instant;

@Embeddable
public class Localizacao {
    private double latitude;
    private double longitude;

    @Column(name = "ultima_localizacao")
    private Instant ultimaLocalizacao;

    @Override
    public String toString() {
        return "Localizacao{" +
                "latitude=" + latitude +
                ", longitude=" + longitude +
                ", ultimaLocalizacao=" + ultimaLocalizacao +
                '}';
    }
}
