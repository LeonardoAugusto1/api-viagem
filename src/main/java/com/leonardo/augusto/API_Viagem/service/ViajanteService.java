package com.leonardo.augusto.API_Viagem.service;

import com.leonardo.augusto.API_Viagem.exception.ViajanteNaoEncontradaException;
import com.leonardo.augusto.API_Viagem.repository.ViajanteRepository;
import org.springframework.stereotype.Service;
import com.leonardo.augusto.API_Viagem.model.Viajante;
import java.util.List;

@Service
public class ViajanteService {

    private final ViajanteRepository viajanteRepository;

    public ViajanteService(ViajanteRepository viajanteRepository) {
        this.viajanteRepository = viajanteRepository;
    }

    public Viajante cadastrar(Viajante viajante) {
        viajante.setAtivo(true);
        return viajanteRepository.save(viajante);
    }

    public List<Viajante> listarViajantes() {
        return viajanteRepository.findAll();
    }

    public Viajante buscarViajantePorId(Long id) {
        return viajanteRepository.findById(id)
                .orElseThrow(() -> new ViajanteNaoEncontradaException("Viajante não encontrado com id:" + id));

    }

    public Viajante atualizar(Long id, Viajante viajante) {
        Viajante viajanteEncontrado = buscarViajantePorId(id);

        viajanteEncontrado.setNome(viajante.getNome());
        viajanteEncontrado.setEmail(viajante.getEmail());

        return viajanteRepository.save(viajanteEncontrado);
    }

    public Viajante desativarViajante(Long id)   {
        Viajante viajante = buscarViajantePorId(id);
       viajante.setAtivo(false);

        return viajanteRepository.save(viajante);

    }
    public Viajante reativarViajante(Long id) {
        Viajante viajante = buscarViajantePorId(id);
        viajante.setAtivo(true);

        return viajanteRepository.save(viajante);

    }
    }

