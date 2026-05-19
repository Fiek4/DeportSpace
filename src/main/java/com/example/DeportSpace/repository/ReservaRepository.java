package com.example.DeportSpace.repository;


import java.time.LocalDate;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.DeportSpace.model.Cancha;
import com.example.DeportSpace.model.Horario;
import com.example.DeportSpace.model.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    boolean existsByCanchaAndHorarioAndFechaReserva(Cancha cancha, Horario horario, LocalDate fechaReserva);

}
