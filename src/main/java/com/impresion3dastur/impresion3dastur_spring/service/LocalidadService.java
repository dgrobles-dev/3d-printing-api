package com.impresion3dastur.impresion3dastur_spring.service;

import com.impresion3dastur.impresion3dastur_spring.dto.LocalidadDTO;
import com.impresion3dastur.impresion3dastur_spring.model.Localidad;
import com.impresion3dastur.impresion3dastur_spring.repository.LocalidadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LocalidadService {

    private final LocalidadRepository localidadRepository;

    @Autowired
    public LocalidadService(LocalidadRepository localidadRepository) {
        this.localidadRepository = localidadRepository;
    }

    // Métodos CRUD
    public List<LocalidadDTO> obtenerTodasLasLocalidadesDTO() {
        List<Localidad> localidades = localidadRepository.findAll();
        return localidades.stream()
                .map(LocalidadDTO::new)
                .collect(Collectors.toList());
    }

    public LocalidadDTO obtenerLocalidadPorIdDTO(Long id) {
        Localidad localidad = localidadRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Localidad no encontrada con ID: " + id));
        return new LocalidadDTO(localidad);
    }

    public LocalidadDTO crearLocalidad(LocalidadDTO localidadDTO) {
        Localidad localidad = localidadDTO.toEntity();
        Localidad nuevaLocalidad = localidadRepository.save(localidad);
        return new LocalidadDTO(nuevaLocalidad);
    }

    public LocalidadDTO actualizarLocalidad(Long id, LocalidadDTO localidadDTO) {
        Localidad localidadExistente = localidadRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Localidad no encontrada con ID: " + id));

        localidadExistente.setNombre(localidadDTO.getNombre());
        localidadExistente.setCodigoPostal(localidadDTO.getCodigoPostal());
        localidadExistente.setRegion(localidadDTO.getRegion());
        localidadExistente.setPais(localidadDTO.getPais());

        Localidad localidadActualizada = localidadRepository.save(localidadExistente);
        return new LocalidadDTO(localidadActualizada);
    }

    public void eliminarLocalidad(Long id) {
        localidadRepository.deleteById(id);
    }

    // Métodos personalizados
    public LocalidadDTO obtenerLocalidadPorNombreDTO(String nombre) {
        Localidad localidad = localidadRepository.findByNombre(nombre)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Localidad no encontrada con nombre: " + nombre));
        return new LocalidadDTO(localidad);
    }

    public LocalidadDTO obtenerLocalidadPorCodigoPostalDTO(String codigoPostal) {
        Localidad localidad = localidadRepository.findByCodigoPostal(codigoPostal)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Localidad no encontrada con código postal: " + codigoPostal));
        return new LocalidadDTO(localidad);
    }

    public List<LocalidadDTO> obtenerLocalidadesPorNombreConteniendoDTO(String nombre) {
        List<Localidad> localidades = localidadRepository.findByNombreContaining(nombre);
        return localidades.stream()
                .map(LocalidadDTO::new)
                .collect(Collectors.toList());
    }

    public List<LocalidadDTO> obtenerTodasLasLocalidadesOrdenadasPorNombreAscendenteDTO() {
        List<Localidad> localidades = localidadRepository.findAllOrderByNombreAsc();
        return localidades.stream()
                .map(LocalidadDTO::new)
                .collect(Collectors.toList());
    }

    public List<LocalidadDTO> obtenerLocalidadesPorRegionDTO(String region) {
        List<Localidad> localidades = localidadRepository.findByRegion(region);
        return localidades.stream()
                .map(LocalidadDTO::new)
                .collect(Collectors.toList());
    }




    public List<Localidad> obtenerTodasLasLocalidades() {
        return localidadRepository.findAll();
    }

    public List<LocalidadDTO> obtenerLocalidadesPorPaisDTO(String pais) {
        List<Localidad> localidades = localidadRepository.findByPais(pais);
        return localidades.stream()
                .map(LocalidadDTO::new)
                .collect(Collectors.toList());
    }

    public List<LocalidadDTO> obtenerLocalidadesConTiendasDTO() {
        List<Localidad> localidades = localidadRepository.findLocalidadesConTiendas();
        return localidades.stream()
                .map(LocalidadDTO::new)
                .collect(Collectors.toList());
    }
}