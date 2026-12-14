package com.leonardo.augusto.API_Viagem;

import com.leonardo.augusto.API_Viagem.controller.ReservaController;
import com.leonardo.augusto.API_Viagem.service.ReservaService;
import com.leonardo.augusto.API_Viagem.utils.StatusReserva;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import com.leonardo.augusto.API_Viagem.model.Reserva;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.mockito.Mockito.verify;

@WebMvcTest(ReservaController.class)
public class ReservaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ReservaService reservaService;

    @Test
    void deveCadastrarReservaComSucesso() throws  Exception{
        Reserva reserva = new Reserva();
        reserva.setSituacao(StatusReserva.CONFIRMADA);
        when(reservaService.cadastrar(any(Reserva.class))).thenReturn(reserva);

        mockMvc.perform(post("/reservas")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"situacao\":\"CONFIRMADA\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.situacao").value("CONFIRMADA"));

        verify(reservaService).cadastrar(any(Reserva.class));
    }
    @Test
    void deveCancelarReservaComSucesso() throws Exception{

      Reserva reserva = new Reserva();
      reserva.setId(1L);
      reserva.setSituacao(StatusReserva.CANCELADA);

      when(reservaService.cancelarReserva(1L)).thenReturn(reserva);

      mockMvc.perform(patch("/reservas/1/cancelar"))
              .andExpect(status().isOk())
              .andExpect(jsonPath("$.situacao").value("CANCELADA"))
              .andExpect(jsonPath("$.id").value(1));

      verify(reservaService).cancelarReserva(1L);
    }

}
