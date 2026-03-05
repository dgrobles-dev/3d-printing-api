package com.impresion3dastur.impresion3dastur_spring.service;

import com.impresion3dastur.impresion3dastur_spring.dto.TiendaDTO;
import com.impresion3dastur.impresion3dastur_spring.model.Tienda;
import com.impresion3dastur.impresion3dastur_spring.repository.TiendaRepository;
import com.impresion3dastur.impresion3dastur_spring.model.Localidad; // Importa el modelo de Localidad
import com.impresion3dastur.impresion3dastur_spring.repository.LocalidadRepository; // Importa el repositorio de Localidad
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TiendaService {

    private final TiendaRepository tiendaRepository;
    private final LocalidadRepository localidadRepository; // Inyecta el repositorio de Localidad

    @Autowired
    public TiendaService(TiendaRepository tiendaRepository, LocalidadRepository localidadRepository) {
        this.tiendaRepository = tiendaRepository;
        this.localidadRepository = localidadRepository; // Asigna el repositorio
    }

    // Métodos CRUD
    public List<TiendaDTO> obtenerTodasLasTiendasDTO() {
        List<Tienda> tiendas = tiendaRepository.findAll();
        return tiendas.stream()
                .map(TiendaDTO::new)
                .collect(Collectors.toList());
    }

    public TiendaDTO obtenerTiendaPorIdDTO(Long id) {
        Tienda tienda = tiendaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tienda no encontrada con ID: " + id));
        return new TiendaDTO(tienda);
    }

    public TiendaDTO crearTienda(TiendaDTO tiendaDTO) {
        Tienda tienda = tiendaDTO.toEntity();

        // Obtener la entidad Localidad usando el localidadId del DTO
        Localidad localidad = localidadRepository.findById(tiendaDTO.getLocalidadId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Localidad no encontrada con ID: " + tiendaDTO.getLocalidadId()));
        tienda.setLocalidad(localidad); // Asignar la Localidad a la Tienda

        Tienda nuevaTienda = tiendaRepository.save(tienda);
        return new TiendaDTO(nuevaTienda);
    }

    public TiendaDTO actualizarTienda(Long id, TiendaDTO tiendaDTO) {
        Tienda tiendaExistente = tiendaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tienda no encontrada con ID: " + id));

        tiendaExistente.setNombre(tiendaDTO.getNombre());
        tiendaExistente.setDireccion(tiendaDTO.getDireccion());
        tiendaExistente.setTelefono(tiendaDTO.getTelefono());
        tiendaExistente.setEmail(tiendaDTO.getEmail());

        // Obtener la entidad Localidad usando el localidadId del DTO
        Localidad localidad = localidadRepository.findById(tiendaDTO.getLocalidadId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Localidad no encontrada con ID: " + tiendaDTO.getLocalidadId()));
        tiendaExistente.setLocalidad(localidad);

        Tienda tiendaActualizada = tiendaRepository.save(tiendaExistente);
        return new TiendaDTO(tiendaActualizada);
    }

    public void eliminarTienda(Long id) {
        tiendaRepository.deleteById(id);
    }

    public List<Tienda> obtenerTodasLasTiendas() {
        return tiendaRepository.findAll();
    }



    // Métodos personalizados
    public TiendaDTO obtenerTiendaPorNombreDTO(String nombre) {
        Tienda tienda = tiendaRepository.findByNombre(nombre)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tienda no encontrada con nombre: " + nombre));
        return new TiendaDTO(tienda);
    }

    public TiendaDTO obtenerTiendaPorEmailDTO(String email) {
        Tienda tienda = tiendaRepository.findByEmail(email)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tienda no encontrada con email: " + email));
        return new TiendaDTO(tienda);
    }

    public List<TiendaDTO> obtenerTiendasPorLocalidadIdDTO(Long localidadId) {
        List<Tienda> tiendas = tiendaRepository.findByLocalidadId(localidadId);
        return tiendas.stream()
                .map(TiendaDTO::new)
                .collect(Collectors.toList());
    }

    public List<TiendaDTO> obtenerTiendasPorDireccionConteniendoDTO(String direccion) {
        List<Tienda> tiendas = tiendaRepository.findByDireccionContaining(direccion);
        return tiendas.stream()
                .map(TiendaDTO::new)
                .collect(Collectors.toList());
    }

    public List<TiendaDTO> obtenerTodasLasTiendasOrdenadasPorNombreAscendenteDTO() {
        List<Tienda> tiendas = tiendaRepository.findAllOrderByNombreAsc();
        return tiendas.stream()
                .map(TiendaDTO::new)
                .collect(Collectors.toList());
    }

    public TiendaDTO obtenerTiendaPorTelefonoDTO(String telefono) {
        Tienda tienda = tiendaRepository.findByTelefono(telefono)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Tienda no encontrada con teléfono: " + telefono));
        return new TiendaDTO(tienda);
    }

    public List<TiendaDTO> obtenerTiendasConEmpleadosDTO() {
        List<Tienda> tiendas = tiendaRepository.findTiendasConEmpleados();
        return tiendas.stream()
                .map(TiendaDTO::new)
                .collect(Collectors.toList());
    }
}
