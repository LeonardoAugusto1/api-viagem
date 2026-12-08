package com.leonardo.augusto.API_Viagem.repository;

import com.leonardo.augusto.API_Viagem.model.Reserva;
import com.leonardo.augusto.API_Viagem.utils.StatusReserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ReservaRepository extends JpaRepository <Reserva, Long> {
    long countByViagemIdAndSituacao(Long viagemId, StatusReserva situacao);
    boolean existsByViagemIdAndViajanteIdAndSituacaoIn(
            Long viagemId,
            Long viajanteId,
            List<StatusReserva> situacoes
    );
    Optional<Reserva> findFirstByViagemIdAndSituacaoOrderByCriadaEmAscIdAsc(
            Long viagemId,
            StatusReserva situacao
    );
}
