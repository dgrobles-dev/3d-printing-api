package com.impresion3dastur.impresion3dastur_spring.controller;

import com.impresion3dastur.impresion3dastur_spring.dto.LocalidadDTO;
import com.impresion3dastur.impresion3dastur_spring.service.LocalidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize; // Import necesario

import java.util.List;

@RestController
@RequestMapping("/api/localidades")
// Proteger TODO el controlador para que solo GESTOR pueda manejar las localidades
@PreAuthorize("hasRole('ROLE_GESTOR')") // ⬅️ Protección a nivel de clase
public class LocalidadController {

    private final LocalidadService localidadService;

    @Autowired
    public LocalidadController(LocalidadService localidadService) {
        this.localidadService = localidadService;
    }

    // Obtener todas las localidades (Hereda la protección de la clase)
    @GetMapping
    public ResponseEntity<List<LocalidadDTO>> obtenerTodasLasLocalidades() {
        List<LocalidadDTO> localidades = localidadService.obtenerTodasLasLocalidadesDTO();
        return ResponseEntity.ok(localidades);
    }

    // Obtener una localidad por ID (Hereda la protección de la clase)
    @GetMapping("/{id}")
    public ResponseEntity<LocalidadDTO> obtenerLocalidadPorId(@PathVariable Long id) {
        LocalidadDTO localidad = localidadService.obtenerLocalidadPorIdDTO(id);
        return ResponseEntity.ok(localidad);
    }

    // Crear una nueva localidad (Hereda la protección de la clase)
    @PostMapping
    public ResponseEntity<LocalidadDTO> crearLocalidad(@RequestBody LocalidadDTO localidadDTO) {
        LocalidadDTO nuevaLocalidad = localidadService.crearLocalidad(localidadDTO);
        return ResponseEntity.ok(nuevaLocalidad);
    }

    // Actualizar una localidad (Hereda la protección de la clase)
    @PutMapping("/{id}")
    public ResponseEntity<LocalidadDTO> actualizarLocalidad(@PathVariable Long id, @RequestBody LocalidadDTO localidadDTO) {
        LocalidadDTO localidadActualizada = localidadService.actualizarLocalidad(id, localidadDTO);
        return ResponseEntity.ok(localidadActualizada);
    }

    // Eliminar una localidad (Hereda la protección de la clase)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLocalidad(@PathVariable Long id) {
        localidadService.eliminarLocalidad(id);
        return ResponseEntity.ok().build();
    }
}