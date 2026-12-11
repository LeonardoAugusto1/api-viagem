package com.leonardo.augusto.API_Viagem.service;

import com.leonardo.augusto.API_Viagem.exception.ViajanteNaoEncontradaException;
import com.leonardo.augusto.API_Viagem.model.Viajante;
import com.leonardo.augusto.API_Viagem.repository.ViajanteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ViajanteServiceTest {

    @Mock
    private ViajanteRepository viajanteRepository;

    @InjectMocks
    private ViajanteService viajanteService;

    @Test
    void  deveCadastrarViajanteComSucesso(){

        Viajante viajante = new Viajante();
        viajante.setNome("Leonardo");
        viajante.setEmail("Leonardo@Gmail.com");

        when(viajanteRepository.save(any(Viajante.class)))
                .thenReturn(viajante);

        Viajante resultado = viajanteService.cadastrar(viajante);

        assertTrue(resultado.isAtivo());

        verify(viajanteRepository).save(viajante);
    }
    @Test
    void deveListarTodosViajantes(){
        List<Viajante> viajantes = List.of(
                new Viajante(),
                new Viajante()
        );

        when(viajanteRepository.findAll()).thenReturn(viajantes);

        List<Viajante> resultado = viajanteService.listarViajantes();

        assertEquals(2,resultado.size());
        verify(viajanteRepository).findAll();
    }

    @Test
    void deveBuscarViajantePorId(){
        Viajante viajante = new Viajante();
        viajante.setNome("Leonardo");
        viajante.setEmail("Leonardo@Gmail.com");

        when(viajanteRepository.findById(1L))
                .thenReturn(Optional.of(viajante));

        Viajante resultado = viajanteService.buscarViajantePorId(1L);

        assertSame(viajante,resultado);
        verify(viajanteRepository).findById(1L);
    }
    @Test
    void deveLancarExcecaoQuandoViajanteNaoExistir() {

        when(viajanteRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(ViajanteNaoEncontradaException.class,
                () -> viajanteService.buscarViajantePorId(1L));

        verify(viajanteRepository).findById(1L);
    }
    @Test
    void deveAtualizarViajanteComSucesso(){
        Viajante viajanteExistente = new Viajante();
        viajanteExistente.setNome("Leonardo");
        viajanteExistente.setEmail("antigo@gmail.com");

        Viajante dadosAtualizados = new Viajante();
        dadosAtualizados.setNome("Leonardo Augusto");
        dadosAtualizados.setEmail("Novo@Gmail.com");

        when(viajanteRepository.findById(1L))
                .thenReturn(Optional.of(viajanteExistente));

        when(viajanteRepository.save(viajanteExistente))
                .thenReturn(viajanteExistente);


        Viajante resultado = viajanteService.atualizar(1L,dadosAtualizados);
        assertEquals("Leonardo Augusto", resultado.getNome());
        assertEquals("Novo@Gmail.com", resultado.getEmail());

        verify(viajanteRepository).findById(1L);
        verify(viajanteRepository).save(viajanteExistente);
    }
    @Test
    void deveDesativarViajanteComSucesso(){
        Viajante viajante = new Viajante();
        viajante.setNome("Leonardo");
        viajante.setEmail("leonardo@gmai.com");
        viajante.setAtivo(true);

        when(viajanteRepository.findById(1L))
                .thenReturn(Optional.of(viajante));

        when(viajanteRepository.save(viajante))
                .thenReturn(viajante);
        Viajante resultado = viajanteService.desativarViajante(1L);

        assertFalse(resultado.isAtivo());

        verify(viajanteRepository).findById(1L);
        verify(viajanteRepository).save(viajante);
    }
    @Test
    void deveReativarViajanteComSucesso() {

        Viajante viajante = new Viajante();
        viajante.setNome("Leonardo");
        viajante.setEmail("leonardo@gmail.com");
        viajante.setAtivo(false);

        when(viajanteRepository.findById(1L))
                .thenReturn(Optional.of(viajante));

        when(viajanteRepository.save(viajante))
                .thenReturn(viajante);
        Viajante resultado = viajanteService.reativarViajante(1L);

        assertTrue(resultado.isAtivo());

        verify(viajanteRepository).findById(1L);
        verify(viajanteRepository).save(viajante);
    }

}