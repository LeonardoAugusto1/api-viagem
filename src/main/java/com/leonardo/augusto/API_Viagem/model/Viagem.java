package com.leonardo.augusto.API_Viagem.model;

import com.leonardo.augusto.API_Viagem.utils.StatusDaViagem;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Viagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime saida;
    private LocalDateTime chegada;

    private int capacidade;

    public int getCapacidade() {
        return capacidade;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }

    public LocalDateTime getChegada() {
        return chegada;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    private String origem;

    private String destino;
    @Enumerated(EnumType.STRING)
    private StatusDaViagem estado;
    private BigDecimal preco;

    public LocalDateTime getSaida() {
        return saida;
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void setReservas(List<Reserva> reservas) {
        this.reservas = reservas;
    }

    @OneToMany(mappedBy = "viagem")
    private List<Reserva> reservas = new ArrayList<>();

    public Viagem() {
    }

    public void setChegada(LocalDateTime chegada) {
        this.chegada = chegada;
    }

    public void setSaida(LocalDateTime saida) {
        this.saida = saida;
    }

    public String getOrigem() {
        return origem;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public StatusDaViagem getEstado() {
        return estado;
    }

    public void setEstado(StatusDaViagem estado) {
        this.estado = estado;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public Viagem(LocalDateTime saida, LocalDateTime chegada, String origem, String destino, StatusDaViagem estado, BigDecimal preco, int capacidade) {
        this.chegada = chegada;
        this.saida = saida;
        this.origem = origem;
        this.destino = destino;
        this.estado = estado;
        this.preco = preco;
        this.capacidade = capacidade;
    }
}
