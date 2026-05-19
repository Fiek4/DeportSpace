package com.example.DeportSpace.DTO;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CanchaRequestDTO {

    @NotBlank(message = "El nombre de la cancha es obligatorio")
    private String nombreCancha;

    @NotBlank(message = "El precio de la reserva es obligatorio")
    private BigDecimal precioReserva;

    @NotBlank(message = "El estado de la cancha es obligatorio")
    private String estado;

    @NotBlank(message = "El tipo de cancha es obligatorio")
    private String tipoCancha;



}
