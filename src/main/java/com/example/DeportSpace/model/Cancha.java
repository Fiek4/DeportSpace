
package com.example.DeportSpace.model;

import java.math.BigDecimal;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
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
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precioReserva;

    @Column(nullable = false, length = 30)
    private String estado;

    // Tipo de cancha (futbol, tenis, etc.)
    @Column(nullable = false)
    private String tipoCancha;

    //una cancha tiene muchos horarios disponibles asociados a ella
    @OneToMany(mappedBy = "cancha", cascade = CascadeType.ALL)
    private List<Horario> horariosDisponibles;
}
