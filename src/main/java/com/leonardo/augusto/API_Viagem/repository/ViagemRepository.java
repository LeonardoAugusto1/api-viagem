package com.leonardo.augusto.API_Viagem.repository;

import com.leonardo.augusto.API_Viagem.model.Viagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ViagemRepository extends JpaRepository<Viagem, Long> {
}
