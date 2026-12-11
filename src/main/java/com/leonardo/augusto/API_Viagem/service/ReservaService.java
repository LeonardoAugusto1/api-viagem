
package com.leonardo.augusto.API_Viagem.service;

import com.leonardo.augusto.API_Viagem.model.Reserva;
import com.leonardo.augusto.API_Viagem.model.Viagem;
import com.leonardo.augusto.API_Viagem.model.Viajante;
import com.leonardo.augusto.API_Viagem.repository.ReservaRepository;
import com.leonardo.augusto.API_Viagem.utils.StatusDaViagem;
import com.leonardo.augusto.API_Viagem.utils.StatusReserva;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;
    private final ViagemService viagemService;
    private final ViajanteService viajanteService;

    public ReservaService(
            ReservaRepository reservaRepository,
            ViagemService viagemService,
            ViajanteService viajanteService) {

        this.reservaRepository = reservaRepository;
        this.viagemService = viagemService;
        this.viajanteService = viajanteService;
    }

    // CADASTRAR RESERVA
    public Reserva cadastrar(Reserva reserva) {

        Viagem viagem = viagemService.buscarViagemPorId(
                reserva.getViagem().getId()
        );

        Viajante viajante = viajanteService.buscarViajantePorId(
                reserva.getViajante().getId()
        );

        if (!viajante.isAtivo()) {
            throw new RuntimeException(
                    "Viajante inativo não pode realizar reservas"
            );
        }

        if (viagem.getEstado() != StatusDaViagem.ABERTA) {
            throw new RuntimeException(
                    "Não é possível reservar uma viagem que não está aberta"
            );
        }

        boolean jaPossuiReserva =
                reservaRepository.existsByViagemIdAndViajanteIdAndSituacaoIn(
                        viagem.getId(),
                        viajante.getId(),
                        List.of(
                                StatusReserva.CONFIRMADA,
                                StatusReserva.EM_ESPERA
                        )
                );

        if (jaPossuiReserva) {
            throw new RuntimeException(
                    "Este viajante já possui uma reserva ativa para esta viagem"
            );
        }

        long reservasConfirmadas =
                reservaRepository.countByViagemIdAndSituacao(
                        viagem.getId(),
                        StatusReserva.CONFIRMADA
                );

        if (reservasConfirmadas < viagem.getCapacidade()) {
            reserva.setSituacao(StatusReserva.CONFIRMADA);
        } else {
            reserva.setSituacao(StatusReserva.EM_ESPERA);
        }

        reserva.setViagem(viagem);
        reserva.setViajante(viajante);
        reserva.setCriadaEm(LocalDateTime.now());

        return reservaRepository.save(reserva);
    }


    // CANCELAR RESERVA
    @Transactional
    public Reserva cancelarReserva(Long id) {

        Reserva reserva = reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException(
                        "Reserva não encontrada com id: " + id
                ));

        if (reserva.getSituacao() == StatusReserva.CANCELADA) {
            throw new RuntimeException(
                    "Esta reserva já está cancelada"
            );
        }

        if (reserva.getSituacao() == StatusReserva.EMBARCADA) {
            throw new RuntimeException(
                    "Não é possível cancelar uma reserva embarcada"
            );
        }

        boolean eraConfirmada =
                reserva.getSituacao() == StatusReserva.CONFIRMADA;

        reserva.setSituacao(StatusReserva.CANCELADA);
        reserva.setDataDaMudanca(LocalDateTime.now());

        reservaRepository.save(reserva);

        if (eraConfirmada) {

            Reserva proximaDaFila =
                    reservaRepository
                            .findFirstByViagemIdAndSituacaoOrderByCriadaEmAscIdAsc(
                                    reserva.getViagem().getId(),
                                    StatusReserva.EM_ESPERA
                            )
                            .orElse(null);

            if (proximaDaFila != null) {

                proximaDaFila.setSituacao(StatusReserva.CONFIRMADA);

                proximaDaFila.setDataDaMudanca(LocalDateTime.now());

                reservaRepository.save(proximaDaFila);
            }
        }

        return reserva;
    }
}
