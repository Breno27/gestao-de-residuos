package br.com.fiap.gestaoderesiduos.service;

import br.com.fiap.gestaoderesiduos.dto.MotoristaCadastroDto;
import br.com.fiap.gestaoderesiduos.dto.MotoristaExibicaoDto;
import br.com.fiap.gestaoderesiduos.model.Motorista;
import br.com.fiap.gestaoderesiduos.repository.MotoristaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class MotoristaServiceTest {

    @Mock
    private MotoristaRepository motoristaRepository;

    @InjectMocks
    private MotoristaService motoristaService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void deveCadastrarMotoristaComSucesso() {
        // Dado
        MotoristaCadastroDto dto = new MotoristaCadastroDto("João Silva", "123456789");
        Motorista motorista = new Motorista(dto.nome(), dto.cnh());

        when(motoristaRepository.save(any(Motorista.class))).thenReturn(motorista);
        MotoristaExibicaoDto motoristaExibicaoDto = motoristaService.cadastrar(dto);

        assertEquals("João Silva", motoristaExibicaoDto.nome());
        assertEquals("123456789", motoristaExibicaoDto.cnh());
        verify(motoristaRepository, times(1)).save(any(Motorista.class));
    }

    @Test
    void deveBuscarMotoristaPorIdComSucesso() {

        Motorista motorista = new Motorista("João Silva", "123456789");
        motorista.setId(1L);

        when(motoristaRepository.findById(1L)).thenReturn(Optional.of(motorista));
        MotoristaExibicaoDto motoristaExibicaoDto = motoristaService.buscaMotoristaPorId(1L);

        assertEquals(1L, motoristaExibicaoDto.id());
        assertEquals("João Silva", motoristaExibicaoDto.nome());
        verify(motoristaRepository, times(1)).findById(1L);
    }

    @Test
    void deveLancarExcecaoQuandoMotoristaNaoEncontrado() {

        when(motoristaRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> motoristaService.buscaMotoristaPorId(1L));
        verify(motoristaRepository, times(1)).findById(1L);
    }

    @Test
    void deveExcluirMotoristaComSucesso() {
        Motorista motorista = new Motorista("João Silva", "123456789");
        motorista.setId(1L);

        when(motoristaRepository.findById(1L)).thenReturn(Optional.of(motorista));
        motoristaService.excluir(1L);

        verify(motoristaRepository, times(1)).delete(motorista);
    }

}
