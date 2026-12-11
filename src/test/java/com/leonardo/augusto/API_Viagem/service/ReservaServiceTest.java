package com.leonardo.augusto.API_Viagem.service;
import com.leonardo.augusto.API_Viagem.model.Reserva;
import com.leonardo.augusto.API_Viagem.model.Viagem;
import com.leonardo.augusto.API_Viagem.model.Viajante;
import com.leonardo.augusto.API_Viagem.repository.ReservaRepository;
import com.leonardo.augusto.API_Viagem.utils.StatusDaViagem;
import com.leonardo.augusto.API_Viagem.utils.StatusReserva;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
    public class ReservaServiceTest {

        @Mock
        private ReservaRepository reservaRepository;

        @Mock
        private ViagemService viagemService;

        @Mock
        private ViajanteService viajanteService;

        @InjectMocks
        private ReservaService reservaService;

        @Test
        void deveCadastrarReservaComSucesso(){
            Viagem viagem = new Viagem();
            viagem.setId(1L);
            viagem.setEstado(StatusDaViagem.ABERTA);
            viagem.setCapacidade(2);

            Viajante viajante = new Viajante();
            viajante.setId(1L);
            viajante.setNome("Leonardo");
            viajante.setEmail("Leonardo@Gmail.com");
            viajante.setAtivo(true);

            Reserva reserva = new Reserva();
            reserva.setViagem(viagem);
            reserva.setViajante(viajante);

            when(viagemService.buscarViagemPorId(1L))
                    .thenReturn(viagem);

            when(viajanteService.buscarViajantePorId(1L))
                    .thenReturn(viajante);
            when(reservaRepository.existsByViagemIdAndViajanteIdAndSituacaoIn(
                    1L,
                    1L,
                    List.of(StatusReserva.CONFIRMADA,StatusReserva.EM_ESPERA)
            )).thenReturn(false);

            when(reservaRepository.countByViagemIdAndSituacao(
                    1L,
                    StatusReserva.CONFIRMADA
            )).thenReturn(0L);

            when(reservaRepository.save(reserva))
                    .thenReturn(reserva);

            Reserva resultado = reservaService.cadastrar(reserva);
            assertEquals(StatusReserva.CONFIRMADA, resultado.getSituacao());
            verify(reservaRepository).save(reserva);
        }
    @Test
    void deveCadastrarReservaEmEsperaQuandoViagemEstiverLotada() {
        Viagem viagem = new Viagem();
        viagem.setId(1L);
        viagem.setEstado(StatusDaViagem.ABERTA);
        viagem.setCapacidade(2);

        Viajante viajante = new Viajante();
        viajante.setId(1L);
        viajante.setNome("Leonardo");
        viajante.setEmail("leonardo@gmail.com");
        viajante.setAtivo(true);

        Reserva reserva = new Reserva();
        reserva.setViagem(viagem);
        reserva.setViajante(viajante);

        when(viagemService.buscarViagemPorId(1L))
                .thenReturn(viagem);

        when(viajanteService.buscarViajantePorId(1L))
                .thenReturn(viajante);

        when(reservaRepository.existsByViagemIdAndViajanteIdAndSituacaoIn(
                1L,
                1L,
                List.of(StatusReserva.CONFIRMADA,StatusReserva.EM_ESPERA)
        )).thenReturn(false);

        when(reservaRepository.countByViagemIdAndSituacao(
                1L,
                StatusReserva.CONFIRMADA
        )).thenReturn(2L);

        when(reservaRepository.save(reserva))
                .thenReturn(reserva);

        Reserva resultado = reservaService.cadastrar(reserva);
        assertEquals(StatusReserva.EM_ESPERA, resultado.getSituacao());
        verify(reservaRepository).save(reserva);
    }
    @Test
    void naoDeveCadastrarReservaDuplicada() {
        Viagem viagem = new Viagem();
        viagem.setId(1L);
        viagem.setEstado(StatusDaViagem.ABERTA);
        viagem.setCapacidade(2);

        Viajante viajante = new Viajante();
        viajante.setId(1L);
        viajante.setNome("Leonardo");
        viajante.setEmail("leonardo@gmail.com");
        viajante.setAtivo(true);

        Reserva reserva = new Reserva();
        reserva.setViagem(viagem);
        reserva.setViajante(viajante);

        when(viagemService.buscarViagemPorId(1L))
                .thenReturn(viagem);

        when(viajanteService.buscarViajantePorId(1L))
                .thenReturn(viajante);

        when(reservaRepository.existsByViagemIdAndViajanteIdAndSituacaoIn(
                1L,
                1L,
                List.of(StatusReserva.CONFIRMADA, StatusReserva.EM_ESPERA)
        )).thenReturn(true);

        assertThrows(RuntimeException.class, () -> {
            reservaService.cadastrar(reserva);
        });
        }
    @Test
    void naoDeveCadastrarReservaParaViajanteInativo() {

        Viagem viagem = new Viagem();
        viagem.setId(1L);
        viagem.setEstado(StatusDaViagem.ABERTA);
        viagem.setCapacidade(2);

        Viajante viajante = new Viajante();
        viajante.setId(1L);
        viajante.setNome("Leonardo");
        viajante.setEmail("leonardo@gmail.com");
        viajante.setAtivo(false);

        Reserva reserva = new Reserva();
        reserva.setViagem(viagem);
        reserva.setViajante(viajante);

        when(viagemService.buscarViagemPorId(1L))
                .thenReturn(viagem);

        when(viajanteService.buscarViajantePorId(1L))
                .thenReturn(viajante);

        assertThrows(RuntimeException.class, () -> {
            reservaService.cadastrar(reserva);
        });
    }
    @Test
    void naoDeveCadastrarReservaEmViagemEncerrada() {

        Viagem viagem = new Viagem();
        viagem.setId(1L);
        viagem.setEstado(StatusDaViagem.ENCERRADA);
        viagem.setCapacidade(2);

        Viajante viajante = new Viajante();
        viajante.setId(1L);
        viajante.setNome("Leonardo");
        viajante.setEmail("leonardo@gmail.com");
        viajante.setAtivo(true);

        Reserva reserva = new Reserva();
        reserva.setViagem(viagem);
        reserva.setViajante(viajante);

        when(viagemService.buscarViagemPorId(1L))
                .thenReturn(viagem);

        when(viajanteService.buscarViajantePorId(1L))
                .thenReturn(viajante);

        assertThrows(RuntimeException.class, () -> {
            reservaService.cadastrar(reserva);
        });
    }
    @Test
    void naoDeveCadastrarReservaEmViagemCancelada() {

        Viagem viagem = new Viagem();
        viagem.setId(1L);
        viagem.setEstado(StatusDaViagem.CANCELADA);
        viagem.setCapacidade(2);

        Viajante viajante = new Viajante();
        viajante.setId(1L);
        viajante.setNome("Leonardo");
        viajante.setEmail("leonardo@gmail.com");
        viajante.setAtivo(true);

        Reserva reserva = new Reserva();
        reserva.setViagem(viagem);
        reserva.setViajante(viajante);

        when(viagemService.buscarViagemPorId(1L))
                .thenReturn(viagem);

        when(viajanteService.buscarViajantePorId(1L))
                .thenReturn(viajante);

        assertThrows(RuntimeException.class, () -> {
            reservaService.cadastrar(reserva);
        });
    }
    @Test
    void deveCancelarReservaComSucesso() {

        Viagem viagem = new Viagem();
        viagem.setId(1L);

        Reserva reserva = new Reserva();
        reserva.setId(1L);
        reserva.setViagem(viagem);
        reserva.setSituacao(StatusReserva.CONFIRMADA);

        when(reservaRepository.findById(1L))
                .thenReturn(Optional.of(reserva));

        when(reservaRepository.findFirstByViagemIdAndSituacaoOrderByCriadaEmAscIdAsc(
                1L,
                StatusReserva.EM_ESPERA
        )).thenReturn(Optional.empty());

        reservaService.cancelarReserva(1L);

        assertEquals(StatusReserva.CANCELADA, reserva.getSituacao());

        verify(reservaRepository).save(reserva);
        assertNotNull(reserva.getDataDaMudanca());
    }
    @Test
    void devePromoverReservaEmEsperaAposCancelamento() {

        Viagem viagem = new Viagem();
        viagem.setId(1L);

        Reserva reservaConfirmada = new Reserva();
        reservaConfirmada.setId(1L);
        reservaConfirmada.setViagem(viagem);
        reservaConfirmada.setSituacao(StatusReserva.CONFIRMADA);

        Reserva reservaEmEspera = new Reserva();
        reservaEmEspera.setId(2L);
        reservaEmEspera.setViagem(viagem);
        reservaEmEspera.setSituacao(StatusReserva.EM_ESPERA);

        when(reservaRepository.findById(1L))
                .thenReturn(Optional.of(reservaConfirmada));

        when(reservaRepository.findFirstByViagemIdAndSituacaoOrderByCriadaEmAscIdAsc(
                1L,
                StatusReserva.EM_ESPERA
        )).thenReturn(Optional.of(reservaEmEspera));

        reservaService.cancelarReserva(1L);

        assertEquals(StatusReserva.CANCELADA, reservaConfirmada.getSituacao());
        assertEquals(StatusReserva.CONFIRMADA, reservaEmEspera.getSituacao());

        verify(reservaRepository).save(reservaConfirmada);
        verify(reservaRepository).save(reservaEmEspera);
    }
    @Test
    void naoDeveCancelarReservaJaCancelada() {

        Reserva reserva = new Reserva();
        reserva.setId(1L);
        reserva.setSituacao(StatusReserva.CANCELADA);

        when(reservaRepository.findById(1L))
                .thenReturn(Optional.of(reserva));

        assertThrows(RuntimeException.class, () -> {
            reservaService.cancelarReserva(1L);
        });

        verify(reservaRepository, never()).save(any(Reserva.class));
    }
    @Test
    void naoDeveCancelarReservaEmbarcada() {

        Reserva reserva = new Reserva();
        reserva.setId(1L);
        reserva.setSituacao(StatusReserva.EMBARCADA);

        when(reservaRepository.findById(1L))
                .thenReturn(Optional.of(reserva));

        assertThrows(RuntimeException.class, () -> {
            reservaService.cancelarReserva(1L);
        });

        verify(reservaRepository, never()).save(any(Reserva.class));
    }
    @Test
    void naoDeveCancelarReservaInexistente() {

        when(reservaRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            reservaService.cancelarReserva(1L);
        });

        verify(reservaRepository, never()).save(any(Reserva.class));
    }
    }


