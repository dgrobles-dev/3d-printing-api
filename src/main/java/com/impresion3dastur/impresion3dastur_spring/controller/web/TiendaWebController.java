package com.impresion3dastur.impresion3dastur_spring.controller.web;

import com.impresion3dastur.impresion3dastur_spring.dto.TiendaDTO;
import com.impresion3dastur.impresion3dastur_spring.model.Localidad;
import com.impresion3dastur.impresion3dastur_spring.service.LocalidadService;
import com.impresion3dastur.impresion3dastur_spring.service.TiendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/tiendas")
public class TiendaWebController {

    private final TiendaService tiendaService;
    private final LocalidadService localidadService;

    @Autowired
    public TiendaWebController(TiendaService tiendaService, LocalidadService localidadService) {
        this.tiendaService = tiendaService;
        this.localidadService = localidadService;
    }

    @GetMapping
    public String listarTiendas(Model model) {
        List<TiendaDTO> tiendas = tiendaService.obtenerTodasLasTiendasDTO();
        model.addAttribute("tiendas", tiendas);
        return "listaTiendas";
    }

    @GetMapping("/crear")
    public String mostrarFormularioCrearTienda(Model model) {
        model.addAttribute("tienda", new TiendaDTO());
        List<Localidad> localidades = localidadService.obtenerTodasLasLocalidades();
        model.addAttribute("localidades", localidades);
        return "crearTienda";
    }

    @PostMapping("/guardar")
    public String guardarTienda(@ModelAttribute TiendaDTO tiendaDTO) {
        tiendaService.crearTienda(tiendaDTO);
        return "redirect:/tiendas";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditarTienda(@PathVariable Long id, Model model) {
        TiendaDTO tienda = tiendaService.obtenerTiendaPorIdDTO(id);
        model.addAttribute("tienda", tienda);
        List<Localidad> localidades = localidadService.obtenerTodasLasLocalidades();
        model.addAttribute("localidades", localidades);
        return "editarTienda";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarTienda(@PathVariable Long id, @ModelAttribute TiendaDTO tiendaDTO) {
        tiendaService.actualizarTienda(id, tiendaDTO);
        return "redirect:/tiendas";
    }

    @GetMapping("/detalle/{id}")
    public String mostrarDetalleTienda(@PathVariable Long id, Model model) {
        TiendaDTO tienda = tiendaService.obtenerTiendaPorIdDTO(id);
        model.addAttribute("tienda", tienda);
        return "detalleTienda";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarTienda(@PathVariable Long id) {
        tiendaService.eliminarTienda(id);
        return "redirect:/tiendas";
    }
}