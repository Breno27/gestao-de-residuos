package br.com.fiap.gestaoderesiduos.repository;

import br.com.fiap.gestaoderesiduos.model.Caminhao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CaminhaoRepository extends JpaRepository<Caminhao, Long> {

    Optional<Caminhao> findById(Long id);

}
