package com.leonardo.augusto.API_Viagem.service;
import com.leonardo.augusto.API_Viagem.model.Viagem;
import com.leonardo.augusto.API_Viagem.repository.ViagemRepository;
import com.leonardo.augusto.API_Viagem.utils.StatusDaViagem;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.leonardo.augusto.API_Viagem.exception.ViagemNaoEncontradaException;
import static org.mockito.Mockito.never;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@ExtendWith(MockitoExtension.class)
public class ViagemServiceTest {

    @Mock
    private ViagemRepository viagemRepository;

    @InjectMocks
    private ViagemService viagemService;

    @Test
    void deveListarTodasAsViagens(){
        // Arrange: preparando os dados
        List<Viagem> viagens = List.of(
                new Viagem(),
                new Viagem()
        );

        when(viagemRepository.findAll()).thenReturn(viagens);
        // Act: executando o método
        List<Viagem> resultado = viagemService.listarViagens();
        // Assert: verificando o resultad
        assertEquals(2,resultado.size());
        verify(viagemRepository).findAll();
    }

    @Test
    void deveBuscarViagemPorId(){
        Viagem viagem = new Viagem();

        when(viagemRepository.findById(1L))
                .thenReturn(Optional.of(viagem));

        Viagem resultado = viagemService.buscarViagemPorId(1L);

        assertSame(viagem,resultado);

        verify(viagemRepository).findById(1L);
    }

    @Test
    void deveLancarExcecaoQuandoViagemNaoExistir(){
        when(viagemRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                ViagemNaoEncontradaException.class,
                () -> viagemService.buscarViagemPorId(1L)
        );
        verify(viagemRepository).findById(1L);
    }

    @Test
    void deveCadastrarViagemComSucesso(){
        Viagem viagem = new Viagem();

        viagem.setCapacidade(4);
        viagem.setPreco(new BigDecimal("150.00"));
        viagem.setSaida(LocalDateTime.of(2027,1,10,10,0));
        viagem.setChegada(LocalDateTime.of(2027,1,10,12,0));

        when(viagemRepository.save(any(Viagem.class)))
                .thenReturn(viagem);

        Viagem resultado = viagemService.cadastrar(viagem);

        assertEquals(StatusDaViagem.ABERTA,resultado.getEstado());
        verify(viagemRepository).save(viagem);
    }

    @Test
    void   naoDeveCadastrarViagemComCapacidadeZero(){
        Viagem viagem = new Viagem();

        viagem.setCapacidade(0);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> viagemService.cadastrar(viagem)
        );
        assertEquals(
                "A capacidade deve ser maior que zero",
                exception.getMessage()
        );
        verify(viagemRepository,never()).save(any(Viagem.class));
    }
    @Test
    void naoDeveCadastrarViagemSemPreco(){

        Viagem viagem = new Viagem();

        viagem.setCapacidade(4);
        viagem.setPreco(null);
        viagem.setSaida(LocalDateTime.of(2027, 1, 10, 10, 0));
        viagem.setChegada(LocalDateTime.of(2027, 1, 10, 12, 0));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> viagemService.cadastrar(viagem)
        );
        assertEquals(
                "É obrigatório ter um preço",
                exception.getMessage()
        );
        verify(viagemRepository, never()).save(any(Viagem.class));
    }
    @Test
    void naoDeveCadastrarViagemComPrecoZero() {

        // Arrange
        Viagem viagem = new Viagem();

        viagem.setCapacidade(4);
        viagem.setPreco(BigDecimal.ZERO);
        viagem.setSaida(LocalDateTime.of(2027, 1, 10, 10, 0));
        viagem.setChegada(LocalDateTime.of(2027, 1, 10, 12, 0));

        // Act e Assert
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> viagemService.cadastrar(viagem)
        );

        assertEquals("Preço precisa ser acima de 0", exception.getMessage());

        verify(viagemRepository, never()).save(any(Viagem.class));
    }
    @Test
    void naoDeveCadastrarViagemComPrecoNegativo() {

        // Arrange
        Viagem viagem = new Viagem();

        viagem.setCapacidade(4);
        viagem.setPreco(new BigDecimal("-50.00"));
        viagem.setSaida(LocalDateTime.of(2027, 1, 10, 10, 0));
        viagem.setChegada(LocalDateTime.of(2027, 1, 10, 12, 0));

        // Act e Assert
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> viagemService.cadastrar(viagem)
        );

        assertEquals("Preço precisa ser acima de 0", exception.getMessage());

        verify(viagemRepository, never()).save(any(Viagem.class));
    }
    @Test
    void naoDeveCadastrarViagemSemDataDeChegada() {

        Viagem viagem = new Viagem();

        viagem.setCapacidade(4);
        viagem.setPreco(new BigDecimal("150.00"));
        viagem.setSaida(LocalDateTime.of(2027, 1, 10, 10, 0));
        viagem.setChegada(null);

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> viagemService.cadastrar(viagem)
        );

        assertEquals(
                "A data de chegada é obrigatória",
                exception.getMessage()
        );

        verify(viagemRepository, never()).save(any(Viagem.class));
    }
    @Test
    void naoDeveCadastrarViagemSemDataDeSaida() {

        Viagem viagem = new Viagem();

        viagem.setCapacidade(4);
        viagem.setPreco(new BigDecimal("150.00"));
        viagem.setSaida(null);
        viagem.setChegada(LocalDateTime.of(2027, 1, 10, 12, 0));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> viagemService.cadastrar(viagem)
        );

        assertEquals(
                "A data de saída é obrigatória",
                exception.getMessage()
        );

        verify(viagemRepository, never()).save(any(Viagem.class));
    }
    @Test
    void naoDeveCadastrarViagemComChegadaAntesDaSaida() {

        Viagem viagem = new Viagem();

        viagem.setCapacidade(4);
        viagem.setPreco(new BigDecimal("150.00"));
        viagem.setSaida(LocalDateTime.of(2027, 1, 10, 12, 0));
        viagem.setChegada(LocalDateTime.of(2027, 1, 10, 10, 0));

        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> viagemService.cadastrar(viagem)
        );

        assertEquals(
                "A data de chegada não pode ser anterior à data de saída",
                exception.getMessage()
        );

        verify(viagemRepository, never()).save(any(Viagem.class));
    }
    @Test
    void deveEncerrarViagemComSucesso() {

        Viagem viagem = new Viagem();
        viagem.setEstado(StatusDaViagem.ABERTA);

        when(viagemRepository.findById(1L))
                .thenReturn(Optional.of(viagem));

        when(viagemRepository.save(any(Viagem.class)))
                .thenReturn(viagem);

        Viagem resultado = viagemService.encerrarViagem(1L);

        assertEquals(StatusDaViagem.ENCERRADA, resultado.getEstado());

        verify(viagemRepository).findById(1L);
        verify(viagemRepository).save(viagem);
    }
    @Test
    void naoDeveEncerrarViagemQueJaEstaEncerrada() {

        // Arrange
        Viagem viagem = new Viagem();
        viagem.setEstado(StatusDaViagem.ENCERRADA);

        when(viagemRepository.findById(1L))
                .thenReturn(Optional.of(viagem));

        // Act e Assert
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> viagemService.encerrarViagem(1L)
        );

        assertEquals(
                "Somente viagens abertas podem ser encerradas",
                exception.getMessage()
        );

        verify(viagemRepository).findById(1L);
        verify(viagemRepository, never()).save(any(Viagem.class));
    }
    @Test
    void deveCancelarViagemComSucesso() {

        // Arrange
        Viagem viagem = new Viagem();
        viagem.setEstado(StatusDaViagem.ABERTA);

        when(viagemRepository.findById(1L))
                .thenReturn(Optional.of(viagem));

        when(viagemRepository.save(any(Viagem.class)))
                .thenReturn(viagem);

        // Act
        Viagem resultado = viagemService.cancelarViagem(1L);

        // Assert
        assertEquals(StatusDaViagem.CANCELADA, resultado.getEstado());

        verify(viagemRepository).findById(1L);
        verify(viagemRepository).save(viagem);
    }
    @Test
    void naoDeveCancelarViagemQueJaEstaEncerrada() {

        // Arrange
        Viagem viagem = new Viagem();
        viagem.setEstado(StatusDaViagem.ENCERRADA);

        when(viagemRepository.findById(1L))
                .thenReturn(Optional.of(viagem));

        // Act e Assert
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> viagemService.cancelarViagem(1L)
        );

        assertEquals(
                "Somente viagens abertas podem ser canceladas",
                exception.getMessage()
        );

        verify(viagemRepository).findById(1L);
        verify(viagemRepository, never()).save(any(Viagem.class));
    }
    @Test
    void deveAtualizarViagemComSucesso() {

        // Arrange
        Viagem viagemExistente = new Viagem();

        viagemExistente.setOrigem("São Paulo");
        viagemExistente.setDestino("Rio de Janeiro");
        viagemExistente.setCapacidade(4);
        viagemExistente.setPreco(new BigDecimal("150.00"));

        Viagem novosDados = new Viagem();

        novosDados.setOrigem("São Paulo");
        novosDados.setDestino("Curitiba");
        novosDados.setCapacidade(5);
        novosDados.setPreco(new BigDecimal("200.00"));
        novosDados.setSaida(LocalDateTime.of(2027, 2, 10, 10, 0));
        novosDados.setChegada(LocalDateTime.of(2027, 2, 10, 15, 0));

        when(viagemRepository.findById(1L))
                .thenReturn(Optional.of(viagemExistente));

        when(viagemRepository.save(any(Viagem.class)))
                .thenReturn(viagemExistente);

        // Act
        Viagem resultado = viagemService.atualizar(1L, novosDados);

        // Assert
        assertEquals("Curitiba", resultado.getDestino());
        assertEquals(5, resultado.getCapacidade());
        assertEquals(new BigDecimal("200.00"), resultado.getPreco());

        verify(viagemRepository).findById(1L);
        verify(viagemRepository).save(viagemExistente);
    }
    @Test
    void naoDeveAtualizarViagemComPrecoZero() {

        // Arrange
        Viagem novosDados = new Viagem();

        novosDados.setCapacidade(4);
        novosDados.setPreco(BigDecimal.ZERO);
        novosDados.setSaida(LocalDateTime.of(2027, 2, 10, 10, 0));
        novosDados.setChegada(LocalDateTime.of(2027, 2, 10, 15, 0));

        // Act e Assert
        RuntimeException exception = assertThrows(
                RuntimeException.class,
                () -> viagemService.atualizar(1L, novosDados)
        );

        assertEquals("Preço precisa ser acima de 0", exception.getMessage());

        // Verificando que o Repository não foi chamado
        verify(viagemRepository, never()).findById(1L);
        verify(viagemRepository, never()).save(any(Viagem.class));
    }
}
