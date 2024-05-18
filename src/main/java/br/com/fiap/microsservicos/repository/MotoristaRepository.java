package br.com.fiap.microsservicos.repository;

import br.com.fiap.microsservicos.model.Motorista;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MotoristaRepository extends JpaRepository<Motorista, Long> {

    Optional<Motorista> findById(Long id);

}
