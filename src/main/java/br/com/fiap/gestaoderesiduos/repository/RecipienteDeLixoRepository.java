package br.com.fiap.gestaoderesiduos.repository;

import br.com.fiap.gestaoderesiduos.model.RecipienteDeLixo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RecipienteDeLixoRepository extends JpaRepository<RecipienteDeLixo, Long> {

    Optional
            <RecipienteDeLixo> findById(Long id);

}
