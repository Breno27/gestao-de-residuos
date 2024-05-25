package br.com.fiap.gestaoderesiduos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class GestaoDeResiduosApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestaoDeResiduosApplication.class, args);
    }

}
