package com.example.DeportSpace.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor 
@NoArgsConstructor
public class ReservaResponseDTO {

    private Long id;
    private String nombreCliente;
    private String nombreCancha;
    private String horario;
    private String fechaReserva;

}
