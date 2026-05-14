
package com.example.DeportSpace.model;

import java.math.BigDecimal;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "canchas")
public class Cancha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombreCancha;

    //precio de la reserva/hora
    @Column(nullable = false)
    private BigDecimal precioReserva;

    // Estado de la reserva (disponible o no)
    @Column(nullable = false)
    private boolean disponible = true;

    // Tipo de cancha (futbol, tenis, etc.)
    @Column(nullable = false)
    private String tipoCancha;
}
