package com.leonardo.augusto.API_Viagem.service;

import com.leonardo.augusto.API_Viagem.exception.ViagemNaoEncontradaException;
import com.leonardo.augusto.API_Viagem.model.Viagem;
import com.leonardo.augusto.API_Viagem.repository.ViagemRepository;
import com.leonardo.augusto.API_Viagem.utils.StatusDaViagem;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ViagemService {

    private ViagemRepository viagemRepository;

    public ViagemService(ViagemRepository viagemRepository) {
        this.viagemRepository = viagemRepository;
    }

    public List<Viagem> listarViagens() {
        return viagemRepository.findAll();
    }

    public Viagem buscarViagemPorId(Long id) {
        return viagemRepository.findById(id)
                .orElseThrow(() -> new ViagemNaoEncontradaException("Viagem não encontrada com id: " + id));
    }

    public Viagem cadastrar(Viagem viagem) {
        validarViagem(viagem);
        viagem.setEstado(StatusDaViagem.ABERTA);
        return viagemRepository.save(viagem);
    }
    public Viagem encerrarViagem(Long id) {
        Viagem viagem = buscarViagemPorId(id);

        if (viagem.getEstado() != StatusDaViagem.ABERTA) {
            throw new RuntimeException("Somente viagens abertas podem ser encerradas");
        }

        viagem.setEstado(StatusDaViagem.ENCERRADA);

        return viagemRepository.save(viagem);
    }
    public Viagem cancelarViagem(Long id) {
        Viagem viagem = buscarViagemPorId(id);

        if (viagem.getEstado() != StatusDaViagem.ABERTA) {
            throw new RuntimeException("Somente viagens abertas podem ser canceladas");
        }

        viagem.setEstado(StatusDaViagem.CANCELADA);

        return viagemRepository.save(viagem);
    }

    public Viagem atualizar(Long id, Viagem viagem) {
        validarViagem(viagem);
        Viagem viagemEncontrada = buscarViagemPorId(id);
        viagemEncontrada.setDestino(viagem.getDestino());
        viagemEncontrada.setOrigem(viagem.getOrigem());
        viagemEncontrada.setSaida(viagem.getSaida());
        viagemEncontrada.setChegada(viagem.getChegada());
        viagemEncontrada.setCapacidade(viagem.getCapacidade());
        viagemEncontrada.setPreco(viagem.getPreco());

        return viagemRepository.save(viagemEncontrada);
    }

    private void validarViagem(Viagem viagem) {
        if (viagem.getCapacidade() <= 0) {
            throw new RuntimeException("A capacidade deve ser maior que zero");
        }
        if (viagem.getPreco() == null) {
            throw new RuntimeException("É obrigatório ter um preço");
        }
        if (viagem.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Preço precisa ser acima de 0");
        }
        if (viagem.getChegada() == null) {
            throw new RuntimeException("A data de chegada é obrigatória");
        }
        if (viagem.getSaida() == null) {
            throw new RuntimeException("A data de saída é obrigatória");
        }
        if (viagem.getChegada().isBefore(viagem.getSaida())) {
            throw new RuntimeException("A data de chegada não pode ser anterior à data de saída");
        }
    }
}