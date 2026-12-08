package com.leonardo.augusto.API_Viagem.controller;

import com.leonardo.augusto.API_Viagem.model.Viagem;
import com.leonardo.augusto.API_Viagem.model.Viajante;
import com.leonardo.augusto.API_Viagem.service.ViagemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Viagens")
public class ViagemController {

    private final ViagemService viagemService;

    @Autowired
   public ViagemController(ViagemService viagemService){this.viagemService = viagemService;}

    @PostMapping
    public ResponseEntity<Viagem> cadastrarviagem(@RequestBody Viagem viagem){
        Viagem viagemCadastrada = viagemService.cadastrar(viagem);
        return ResponseEntity.ok(viagemCadastrada);
    }

    @GetMapping
    public List<Viagem> listartodos(){return viagemService.listarViagens();}

    @GetMapping("/{id}")
    public ResponseEntity<Viagem> buscarporId(@PathVariable Long id){
        return ResponseEntity.ok(viagemService.buscarViagemPorId(id));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Viagem> atualizar(
            @PathVariable Long id,
            @RequestBody Viagem viagem) {

        Viagem viagemAtualizada = viagemService.atualizar(id, viagem);

        return ResponseEntity.ok(viagemAtualizada);
    }
    @PatchMapping("/{id}/encerrar")
    public ResponseEntity<Viagem> encerrar(@PathVariable Long id){
        Viagem viagemEncerrada = viagemService.encerrarViagem(id);

        return ResponseEntity.ok(viagemEncerrada);
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<Viagem> cancelar(@PathVariable Long id){
        Viagem viagemCancelada = viagemService.cancelarViagem(id);

        return  ResponseEntity.ok(viagemCancelada);
    }
}
