package com.leonardo.augusto.API_Viagem.controller;
import com.leonardo.augusto.API_Viagem.model.Viajante;
import com.leonardo.augusto.API_Viagem.service.ViajanteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Viajantes")
public class ViajanteController {

    private final ViajanteService viajanteService;

    @Autowired
    public ViajanteController(ViajanteService viajanteService){this.viajanteService = viajanteService;
    }

    @PostMapping
    public ResponseEntity<Viajante> cadastrarviajante(@RequestBody Viajante viajante){
        Viajante viajanteCadastrada = viajanteService.cadastrar(viajante);
        return ResponseEntity.ok(viajanteCadastrada);
    }

    @GetMapping
    public List<Viajante> listartodos(){return viajanteService.listarViajantes();}

    @GetMapping("/{id}")
    public ResponseEntity<Viajante> buscarporId(@PathVariable Long id){
        return ResponseEntity.ok(viajanteService.buscarViajantePorId(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Viajante> atualizar(
            @PathVariable Long id,
            @RequestBody Viajante viajante) {

        Viajante ViajanteAtualizado = viajanteService.atualizar(id, viajante);

        return ResponseEntity.ok(ViajanteAtualizado);
    }
    @PatchMapping("/{id}/desativar")
    public ResponseEntity<Viajante> desativar(@PathVariable Long id){
        Viajante desativarViajante = viajanteService.desativarViajante(id);

        return ResponseEntity.ok(desativarViajante);
    }

    @PatchMapping("/{id}/reativar")
    public ResponseEntity<Viajante> reativar(@PathVariable Long id){
        Viajante ativarViajante = viajanteService.reativarViajante(id);

        return  ResponseEntity.ok(ativarViajante);
    }
}
