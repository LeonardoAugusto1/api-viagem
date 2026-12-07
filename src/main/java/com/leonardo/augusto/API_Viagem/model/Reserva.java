package com.leonardo.augusto.API_Viagem.model;

import com.leonardo.augusto.API_Viagem.utils.StatusReserva;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity

public class Reserva {

    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;
    @Enumerated(EnumType.STRING)
    private StatusReserva situacao;

    private BigDecimal valorPagoSimulado;

    private BigDecimal valorReembolsado;

    private LocalDateTime dataDaMudanca;


    public Viajante getViajante() {
        return viajante;
    }

    public void setViajante(Viajante viajante) {
        this.viajante = viajante;
    }

    public Viagem getViagem() {
        return viagem;
    }

    public void setViagem(Viagem viagem) {
        this.viagem = viagem;
    }

    @ManyToOne
    @JoinColumn(name = "viagem_id")
    private Viagem viagem;

    @ManyToOne
    @JoinColumn(name = "viajante_id")
    private Viajante viajante;




    public Reserva(){
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public StatusReserva getSituacao() {
        return situacao;
    }

    public void setSituacao(StatusReserva situacao) {
        this.situacao = situacao;
    }

    public BigDecimal getValorPagoSimulado() {
        return valorPagoSimulado;
    }

    public void setValorPagoSimulado(BigDecimal valorPagoSimulado) {
        this.valorPagoSimulado = valorPagoSimulado;
    }

    public BigDecimal getValorReembolsado() {
        return valorReembolsado;
    }

    public void setValorReembolsado(BigDecimal valorReembolsado) {
        this.valorReembolsado = valorReembolsado;
    }

    public LocalDateTime getDataDaMudanca() {
        return dataDaMudanca;
    }

    public void setDataDaMudanca(LocalDateTime dataDaMudanca) {
        this.dataDaMudanca = dataDaMudanca;
    }

    public LocalDateTime getCriadaEm() {
        return criadaEm;
    }

    public void setCriadaEm(LocalDateTime criadaEm) {
        this.criadaEm = criadaEm;
    }

    private LocalDateTime criadaEm = LocalDateTime.now();

    public Reserva(StatusReserva situacao, BigDecimal valorPagoSimulado, BigDecimal valorReembolsado, LocalDateTime dataDaMudanca, Viagem viagem, Viajante viajante, LocalDateTime criadaEm) {
        this.situacao = situacao;
        this.valorPagoSimulado = valorPagoSimulado;
        this.valorReembolsado = valorReembolsado;
        this.dataDaMudanca = dataDaMudanca;
        this.viagem = viagem;
        this.viajante = viajante;
        this.criadaEm = criadaEm;
    }
}
