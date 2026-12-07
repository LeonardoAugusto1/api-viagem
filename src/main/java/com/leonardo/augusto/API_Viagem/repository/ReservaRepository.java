package com.leonardo.augusto.API_Viagem.repository;

import com.leonardo.augusto.API_Viagem.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository extends JpaRepository <Reserva, Long> {
}
