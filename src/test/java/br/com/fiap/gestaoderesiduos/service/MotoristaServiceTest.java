package br.com.fiap.gestaoderesiduos.service;

import br.com.fiap.gestaoderesiduos.dto.MotoristaCadastroDto;
import br.com.fiap.gestaoderesiduos.dto.MotoristaExibicaoDto;
import br.com.fiap.gestaoderesiduos.model.Motorista;
import br.com.fiap.gestaoderesiduos.repository.MotoristaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class MotoristaServiceTest {

    @Mock
    private MotoristaRepository motoristaRepository;

    @InjectMocks
    private MotoristaService motoristaService;

    public MotoristaServiceTest() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void deveCadastrarMotorista() {

        MotoristaCadastroDto dto = new MotoristaCadastroDto("João", "12345678901");
        Motorista motorista = new Motorista("João", "12345678901");

        when(motoristaRepository.save(any(Motorista.class))).thenReturn(motorista);

        MotoristaExibicaoDto result = motoristaService.cadastrar(dto);
        assertEquals(dto.nome(), result.nome());

        verify(motoristaRepository, times(1)).save(any(Motorista.class));
    }

    @Test
    public void deveBuscarMotoristaPorId() {

        Motorista motorista = new Motorista("João", "12345678901");
        motorista.setId(1L);
        when(motoristaRepository.findById(1L)).thenReturn(Optional.of(motorista));

        MotoristaExibicaoDto result = motoristaService.buscaMotoristaPorId(1L);

        assertEquals(motorista.getNome(), result.nome());
    }

    @Test
    public void deveLancarExcecaoQuandoMotoristaNaoEncontrado() {

        when(motoristaRepository.findById(anyLong())).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> motoristaService.buscaMotoristaPorId(1L));
    }
}
