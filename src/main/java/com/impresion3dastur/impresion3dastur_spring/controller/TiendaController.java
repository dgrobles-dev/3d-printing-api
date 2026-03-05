package com.impresion3dastur.impresion3dastur_spring.controller;

import com.impresion3dastur.impresion3dastur_spring.dto.TiendaDTO;
import com.impresion3dastur.impresion3dastur_spring.service.TiendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tiendas")
public class TiendaController {

    private final TiendaService tiendaService;

    @Autowired
    public TiendaController(TiendaService tiendaService) {
        this.tiendaService = tiendaService;
    }

    // Obtener todas las tiendas
    @GetMapping
    public ResponseEntity<List<TiendaDTO>> obtenerTodasLasTiendas() {
        List<TiendaDTO> tiendas = tiendaService.obtenerTodasLasTiendasDTO();
        return ResponseEntity.ok(tiendas);
    }
    //Obtener tienda por id
    @GetMapping("/{id}")
    public ResponseEntity<TiendaDTO> obtenerTiendaPorId(@PathVariable Long id){
        TiendaDTO tiendaDTO = tiendaService.obtenerTiendaPorIdDTO(id);
        return ResponseEntity.ok(tiendaDTO);
    }

    // Crear una nueva tienda
    @PostMapping
    public ResponseEntity<TiendaDTO> crearTienda(@RequestBody TiendaDTO tiendaDTO) {
        TiendaDTO nuevaTienda = tiendaService.crearTienda(tiendaDTO);
        return ResponseEntity.ok(nuevaTienda);
    }

    // Actualizar una tienda
    @PutMapping("/{id}")
    public ResponseEntity<TiendaDTO> actualizarTienda(@PathVariable Long id, @RequestBody TiendaDTO tiendaDTO) {
        TiendaDTO tiendaActualizada = tiendaService.actualizarTienda(id, tiendaDTO);
        return ResponseEntity.ok(tiendaActualizada);
    }

    // Eliminar una tienda
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTienda(@PathVariable Long id) {
        tiendaService.eliminarTienda(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<TiendaDTO> obtenerTiendaPorNombre(@PathVariable String nombre) {
        TiendaDTO tiendaDTO = tiendaService.obtenerTiendaPorNombreDTO(nombre);
        return ResponseEntity.ok(tiendaDTO);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<TiendaDTO> obtenerTiendaPorEmail(@PathVariable String email) {
        TiendaDTO tiendaDTO = tiendaService.obtenerTiendaPorEmailDTO(email);
        return ResponseEntity.ok(tiendaDTO);
    }

    @GetMapping("/localidad/{localidadId}")
    public ResponseEntity<List<TiendaDTO>> obtenerTiendasPorLocalidadId(@PathVariable Long localidadId) {
        List<TiendaDTO> tiendasDTO = tiendaService.obtenerTiendasPorLocalidadIdDTO(localidadId);
        return ResponseEntity.ok(tiendasDTO);
    }

    @GetMapping("/direccion-conteniendo/{direccion}")
    public ResponseEntity<List<TiendaDTO>> obtenerTiendasPorDireccionConteniendo(@PathVariable String direccion) {
        List<TiendaDTO> tiendas = tiendaService.obtenerTiendasPorDireccionConteniendoDTO(direccion);
        return ResponseEntity.ok(tiendas);
    }

    @GetMapping("/ordenadas-nombre")
    public ResponseEntity<List<TiendaDTO>> obtenerTodasLasTiendasOrdenadasPorNombreAscendente() {
        List<TiendaDTO> tiendas = tiendaService.obtenerTodasLasTiendasOrdenadasPorNombreAscendenteDTO();
        return ResponseEntity.ok(tiendas);
    }

    @GetMapping("/telefono/{telefono}")
    public ResponseEntity<TiendaDTO> obtenerTiendaPorTelefono(@PathVariable String telefono) {
        TiendaDTO tiendaDTO = tiendaService.obtenerTiendaPorTelefonoDTO(telefono);
        return ResponseEntity.ok(tiendaDTO);
    }

    @GetMapping("/con-empleados")
    public ResponseEntity<List<TiendaDTO>> obtenerTiendasConEmpleados() {
        List<TiendaDTO> tiendasDTO = tiendaService.obtenerTiendasConEmpleadosDTO();
        return ResponseEntity.ok(tiendasDTO);
    }
}
