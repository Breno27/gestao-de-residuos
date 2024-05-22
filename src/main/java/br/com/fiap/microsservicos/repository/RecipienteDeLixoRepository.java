package br.com.fiap.microsservicos.repository;

import br.com.fiap.microsservicos.model.RecipienteDeLixo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RecipienteDeLixoRepository extends JpaRepository<RecipienteDeLixo, Long> {

    Optional
            <RecipienteDeLixo> findById(Long id);

}
