package br.com.fiap.gestaoderesiduos.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.math.BigDecimal;
import java.time.Instant;

@Embeddable
public class Localizacao {

    @Column(precision = 10, scale = 7)
    private BigDecimal latitude;

    @Column(precision = 10, scale = 7)
    private BigDecimal longitude;

    @Column(name = "ULTIMA_LOCALIZACAO")
    private Instant ultimaLocalizacao;

    public Localizacao() {
    }

    public Localizacao(BigDecimal latitude, BigDecimal longitude, Instant ultimaLocalizacao) {
        this.latitude = latitude;
        this.longitude = longitude;
        this.ultimaLocalizacao = ultimaLocalizacao;
    }

    public BigDecimal getLatitude() {
        return latitude;
    }

    public void setLatitude(BigDecimal latitude) {
        this.latitude = latitude;
    }

    public BigDecimal getLongitude() {
        return longitude;
    }

    public void setLongitude(BigDecimal longitude) {
        this.longitude = longitude;
    }

    public Instant getUltimaLocalizacao() {
        return ultimaLocalizacao;
    }

    public void setUltimaLocalizacao(Instant ultimaLocalizacao) {
        this.ultimaLocalizacao = ultimaLocalizacao;
    }


    @Override
    public String toString() {
        return "Localizacao{" +
                "latitude=" + latitude +
                ", longitude=" + longitude +
                ", ultimaLocalizacao=" + ultimaLocalizacao +
                '}';
    }
}
