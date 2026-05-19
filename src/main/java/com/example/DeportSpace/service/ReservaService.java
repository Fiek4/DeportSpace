package com.example.DeportSpace.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.DeportSpace.DTO.ReservaRequestDTO;
import com.example.DeportSpace.DTO.ReservaResponseDTO;
import com.example.DeportSpace.model.Cancha;
import com.example.DeportSpace.model.Cliente;
import com.example.DeportSpace.model.Horario;
import com.example.DeportSpace.model.Reserva;
import com.example.DeportSpace.repository.CanchaRepository;
import com.example.DeportSpace.repository.ClienteRepository;
import com.example.DeportSpace.repository.HorarioRepository;
import com.example.DeportSpace.repository.ReservaRepository;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReservaService {

    private final HorarioRepository horarioRepository;
    private final ReservaRepository reservaRepository;
    private final ClienteRepository clienteRepository;
    private final CanchaRepository canchaRepository;

   @Transactional
   public ReservaResponseDTO crearReserva(ReservaRequestDTO request){

    log.info("Iniciando proceso de creación de reserva. ClienteID: {}, CanchaID: {}, HorarioID: {}, Fecha: {}"
        ,request.getClienteId(), request.getCanchaId(), request.getHorarioId(), request.getFechaReserva());
    try{
        Cliente cliente = clienteRepository.findById(request.getClienteId())
            .orElseThrow(() -> {
                log.error("Cliente no encontrado. ID: {}", request.getClienteId());
                return new RuntimeException("Cliente no encontrado");
            });

            Cancha cancha = canchaRepository.findById(request.getCanchaId())
            .orElseThrow(() -> {
                log.error("Validación fallida: La cancha con ID {} no existe.", request.getCanchaId());
                return new RuntimeException("Cancha no encontrada");
            });

            Horario horario = horarioRepository.findById(request.getHorarioId())
            .orElseThrow(() -> {
                log.error("Validación fallida: El horario con ID {} no existe.", request.getHorarioId());
                return new RuntimeException("Horario no encontrado");
            });

            boolean canchaOcupada = reservaRepository.existsByCanchaAndHorarioAndFechaReserva(cancha, horario, request.getFechaReserva());
            if (canchaOcupada) {
                log.error("Validación fallida: La cancha {} ya está reservada para el horario {} en la fecha {}.", cancha.getNombreCancha(),
                horario.getHoraInicio(), request.getFechaReserva());
                throw new RuntimeException("La cancha ya está reservada para el horario y fecha especificados");
            }

            //mapear DTO a entidad
            Reserva reserva = new Reserva();
            reserva.setCliente(cliente);
            reserva.setCancha(cancha);  
            reserva.setHorario(horario);
            reserva.setFechaReserva(request.getFechaReserva());

            //guardar reserva en la base de datos
            Reserva reservaGuardada = reservaRepository.save(reserva);
            log.info("Reserva creada exitosamente. ID: {}", reservaGuardada.getId(), cliente.getNombre());
            return convertirAResponseDTO(reservaGuardada);
        }catch(Exception e){
            log.error("Error al crear la reserva: {}", e.getMessage());
            throw e;
        }
    }

    @Transactional(readOnly = true)
    public List<ReservaResponseDTO> obtenerTodasLasReservas(){

        log.info("Solicitando todas las reservas");
        List<Reserva> reservas = reservaRepository.findAll();
        log.info("Reservas obtenidas exitosamente. Total: {}", reservas.size());

        return reservas.stream().map(this::convertirAResponseDTO).collect(Collectors.toList());
    }
    

    private ReservaResponseDTO convertirAResponseDTO(Reserva reserva) {
        return new ReservaResponseDTO(
                reserva.getId(),
                reserva.getCliente().getNombre(),
                reserva.getCancha().getNombreCancha(),
                reserva.getHorario().getHoraInicio(),
                reserva.getFechaReserva().toString()
        );
    }

}
