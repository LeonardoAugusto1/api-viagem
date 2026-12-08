
package com.leonardo.augusto.API_Viagem.controller;

import com.leonardo.augusto.API_Viagem.model.Reserva;
import com.leonardo.augusto.API_Viagem.service.ReservaService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService reservaService;

    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    @PostMapping
    public Reserva cadastrar(@RequestBody Reserva reserva) {
        return reservaService.cadastrar(reserva);
    }

    @PatchMapping("/{id}/cancelar")
    public Reserva cancelarReserva(@PathVariable Long id) {
        return reservaService.cancelarReserva(id);
    }
}
