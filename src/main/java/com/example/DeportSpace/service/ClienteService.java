package com.example.DeportSpace.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.DeportSpace.DTO.ClienteRequestDTO;
import com.example.DeportSpace.DTO.ClienteResponseDTO;
import com.example.DeportSpace.model.Cliente;
import com.example.DeportSpace.repository.ClienteRepository;


import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    @Transactional
    public ClienteResponseDTO crearCliente(ClienteRequestDTO request){
        log.info("Iniciando registro de nuevo Cliente",request.getNombre(),request.getRun());
        try{
            if (clienteRepository.existsByRun(request.getRun())) {
                log.warn("El cliente con RUN {} ya existe", request.getRun());
                throw new IllegalArgumentException("El cliente con RUN " + request.getRun() + " ya existe");
            }

            Cliente cliente = new Cliente();
            cliente.setRun(request.getRun());
            cliente.setNombre(request.getNombre());
            cliente.setTelefono(request.getTelefono());
            cliente.setEmail(request.getEmail());

            Cliente clienteGuardado = clienteRepository.save(cliente);
            log.info("Cliente registrado exitosamente con Id asignado: {}", clienteGuardado.getId());

            return convertirAResponseDTO(clienteGuardado);
        

        } catch (Exception e) {
            log.error("Error al crear cliente", e);
            throw new RuntimeException("Error al crear cliente", e);
        }

    }

    @Transactional(readOnly = true)
    public List<ClienteResponseDTO> obtenerTodosLosClientes(){

        log.info("Solicitando lsitado global de clientes");
        List<Cliente> clientes = clienteRepository.findAll();
        log.info("Listado de clientes obtenido exitosamente. Total clientes: {}", clientes.size());
        return clientes.stream()
            .map(this::convertirAResponseDTO)
            .collect(Collectors.toList());
    }

    private ClienteResponseDTO convertirAResponseDTO(Cliente cliente) {
        ClienteResponseDTO responseDTO = new ClienteResponseDTO();
        responseDTO.setRun(cliente.getRun());
        responseDTO.setNombre(cliente.getNombre());
        responseDTO.setTelefono(cliente.getTelefono());
        responseDTO.setEmail(cliente.getEmail());
        return responseDTO;
    }

}
