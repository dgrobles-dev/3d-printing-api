package com.impresion3dastur.impresion3dastur_spring.controller;

import com.impresion3dastur.impresion3dastur_spring.dto.Impresion3DDTO;
import com.impresion3dastur.impresion3dastur_spring.service.Impresion3DService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.access.prepost.PreAuthorize; // Import necesario

import java.util.List;

@RestController
@RequestMapping("/api/impresiones3d")
// Proteger TODO el controlador para que solo GESTOR pueda manejar las impresiones
@PreAuthorize("hasRole('ROLE_GESTOR')") // ⬅️ Protección a nivel de clase
public class Impresion3DController {

    private final Impresion3DService impresion3DService;

    @Autowired
    public Impresion3DController(Impresion3DService impresion3DService) {
        this.impresion3DService = impresion3DService;
    }

    // Obtener todas las impresiones (Hereda la protección de la clase)
    @GetMapping
    public ResponseEntity<List<Impresion3DDTO>> obtenerTodasLasImpresiones() {
        List<Impresion3DDTO> impresiones = impresion3DService.obtenerTodasLasImpresionesDTO();
        return ResponseEntity.ok(impresiones);
    }

    // Obtener una impresión por ID (Hereda la protección de la clase)
    @GetMapping("/{id}")
    public ResponseEntity<Impresion3DDTO> obtenerImpresionPorId(@PathVariable Long id) {
        Impresion3DDTO impresion = impresion3DService.obtenerImpresionPorIdDTO(id);
        return ResponseEntity.ok(impresion);
    }

    // Crear una nueva impresión (Hereda la protección de la clase)
    @PostMapping
    public ResponseEntity<Impresion3DDTO> crearImpresion(@RequestBody Impresion3DDTO impresion3dDTO) {
        Impresion3DDTO nuevaImpresion = impresion3DService.crearImpresion(impresion3dDTO);
        return ResponseEntity.ok(nuevaImpresion);
    }

    // Actualizar una impresión (Hereda la protección de la clase)
    @PutMapping("/{id}")
    public ResponseEntity<Impresion3DDTO> actualizarImpresion(@PathVariable Long id, @RequestBody Impresion3DDTO impresion3dDTO) {
        Impresion3DDTO impresionActualizada = impresion3DService.actualizarImpresion(id, impresion3dDTO);
        return ResponseEntity.ok(impresionActualizada);
    }

    // Eliminar una impresión (Hereda la protección de la clase)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarImpresion(@PathVariable Long id) {
        impresion3DService.eliminarImpresion(id);
        return ResponseEntity.ok().build();
    }
}