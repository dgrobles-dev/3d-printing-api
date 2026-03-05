package com.impresion3dastur.impresion3dastur_spring.service;

import com.impresion3dastur.impresion3dastur_spring.dto.EmpleadoDTO;
import com.impresion3dastur.impresion3dastur_spring.model.Empleado;
import com.impresion3dastur.impresion3dastur_spring.model.Tienda;
import com.impresion3dastur.impresion3dastur_spring.repository.EmpleadoRepository;
import com.impresion3dastur.impresion3dastur_spring.repository.TiendaRepository; // Importa el repositorio de Tienda
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;
    private final TiendaRepository tiendaRepository; // Agrega el repositorio de Tienda

    @Autowired
    public EmpleadoService(EmpleadoRepository empleadoRepository, TiendaRepository tiendaRepository) {
        this.empleadoRepository = empleadoRepository;
        this.tiendaRepository = tiendaRepository;
    }

    // Métodos CRUD
    public List<EmpleadoDTO> obtenerTodosLosEmpleados() {
        List<Empleado> empleados = empleadoRepository.findAll();
        return empleados.stream()
                .map(EmpleadoDTO::new)
                .collect(Collectors.toList());
    }

    public EmpleadoDTO obtenerEmpleadoPorId(Long id) {
        Empleado empleado = empleadoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Empleado no encontrado con ID: " + id));
        return new EmpleadoDTO(empleado);
    }

    public EmpleadoDTO crearEmpleado(EmpleadoDTO empleadoDTO) {
        Empleado empleado = empleadoDTO.toEntity();
        // Busca la tienda por el ID proporcionado en el DTO
        Tienda tienda = tiendaRepository.findById(empleadoDTO.getTiendaId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tienda no encontrada con ID: " + empleadoDTO.getTiendaId()));
        empleado.setTienda(tienda); // Asigna la tienda al empleado
        Empleado empleadoGuardado = empleadoRepository.save(empleado);
        return new EmpleadoDTO(empleadoGuardado);
    }

    public EmpleadoDTO actualizarEmpleado(Long id, EmpleadoDTO empleadoDTO) {
        Empleado empleadoExistente = empleadoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Empleado no encontrado con ID: " + id));

        empleadoExistente.setNombre(empleadoDTO.getNombre());
        empleadoExistente.setApellido(empleadoDTO.getApellido());
        empleadoExistente.setCargo(empleadoDTO.getCargo());
        empleadoExistente.setTelefono(empleadoDTO.getTelefono());
        empleadoExistente.setEmail(empleadoDTO.getEmail());

        // Busca y asigna la tienda
        Tienda tienda = tiendaRepository.findById(empleadoDTO.getTiendaId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tienda no encontrada con ID: " + empleadoDTO.getTiendaId()));
        empleadoExistente.setTienda(tienda);

        Empleado empleadoActualizado = empleadoRepository.save(empleadoExistente);
        return new EmpleadoDTO(empleadoActualizado);
    }

    public void eliminarEmpleado(Long id) {
        empleadoRepository.deleteById(id);
    }

    // Métodos personalizados
    public EmpleadoDTO obtenerEmpleadoPorEmail(String email) {
        Empleado empleado = empleadoRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Empleado no encontrado con email: " + email));
        return new EmpleadoDTO(empleado);
    }

    public List<EmpleadoDTO> obtenerEmpleadosPorNombre(String nombre) {
        List<Empleado> empleados = empleadoRepository.findByNombre(nombre);
        return empleados.stream()
                .map(EmpleadoDTO::new)
                .collect(Collectors.toList());
    }

    public List<EmpleadoDTO> obtenerEmpleadosPorNombreYApellido(String nombre, String apellido) {
        List<Empleado> empleados = empleadoRepository.findByNombreAndApellido(nombre, apellido);
        return empleados.stream()
                .map(EmpleadoDTO::new)
                .collect(Collectors.toList());
    }

    public List<EmpleadoDTO> obtenerEmpleadosPorTiendaId(Long tiendaId) {
        List<Empleado> empleados = empleadoRepository.findByTiendaId(tiendaId);
        return empleados.stream()
                .map(EmpleadoDTO::new)
                .collect(Collectors.toList());
    }

    public List<EmpleadoDTO> obtenerEmpleadosPorCargo(String cargo) {
        List<Empleado> empleados =  empleadoRepository.findByCargo(cargo);
        return empleados.stream()
                .map(EmpleadoDTO::new)
                .collect(Collectors.toList());
    }

    public List<EmpleadoDTO> obtenerTodosLosEmpleadosOrdenadosPorApellido() {
        List<Empleado> empleados = empleadoRepository.findAllOrderByApellidoAsc();
        return empleados.stream()
                .map(EmpleadoDTO::new)
                .collect(Collectors.toList());
    }

    public List<EmpleadoDTO> obtenerEmpleadosPorNombreOApellido(String nombre, String apellido) {
        List<Empleado> empleados = empleadoRepository.findByNombreOrApellido(nombre, apellido);
        return empleados.stream()
                .map(EmpleadoDTO::new)
                .collect(Collectors.toList());
    }
}