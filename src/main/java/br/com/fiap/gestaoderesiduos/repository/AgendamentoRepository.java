package br.com.fiap.gestaoderesiduos.repository;

import br.com.fiap.gestaoderesiduos.model.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    Optional<Agendamento> findById(Long id);

}

