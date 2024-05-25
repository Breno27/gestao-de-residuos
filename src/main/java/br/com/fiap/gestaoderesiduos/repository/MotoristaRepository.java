package br.com.fiap.gestaoderesiduos.repository;

import br.com.fiap.gestaoderesiduos.model.Motorista;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MotoristaRepository extends JpaRepository<Motorista, Long> {

    Optional<Motorista> findById(Long id);

}
