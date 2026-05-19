package com.example.DeportSpace.DTO;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CanchaResponseDTO {

    private Long id;
    private String nombreCancha;
    private String estado;
    private String tipoCancha;
    private BigDecimal precioReserva;

}
