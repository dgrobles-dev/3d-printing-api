package com.impresion3dastur.impresion3dastur_spring.controller.web;

import com.impresion3dastur.impresion3dastur_spring.dto.LocalidadDTO;
import com.impresion3dastur.impresion3dastur_spring.service.LocalidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/localidades")
public class LocalidadWebController {

    private final LocalidadService localidadService;

    @Autowired
    public LocalidadWebController(LocalidadService localidadService) {
        this.localidadService = localidadService;
    }

    @GetMapping
    public String listarLocalidades(Model model) {
        List<LocalidadDTO> localidades = localidadService.obtenerTodasLasLocalidadesDTO();
        model.addAttribute("localidades", localidades);
        return "listaLocalidades";
    }

    @GetMapping("/crear")
    public String mostrarFormularioCrearLocalidad(Model model) {
        model.addAttribute("localidad", new LocalidadDTO());
        return "crearLocalidad";
    }

    @PostMapping("/guardar")
    public String guardarLocalidad(@ModelAttribute LocalidadDTO localidadDTO) {
        localidadService.crearLocalidad(localidadDTO);
        return "redirect:/localidades";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditarLocalidad(@PathVariable Long id, Model model) {
        LocalidadDTO localidad = localidadService.obtenerLocalidadPorIdDTO(id);
        model.addAttribute("localidad", localidad);
        return "editarLocalidad";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarLocalidad(@PathVariable Long id, @ModelAttribute LocalidadDTO localidadDTO) {
        localidadService.actualizarLocalidad(id, localidadDTO);
        return "redirect:/localidades";
    }

    @GetMapping("/detalle/{id}")
    public String mostrarDetalleLocalidad(@PathVariable Long id, Model model) {
        LocalidadDTO localidad = localidadService.obtenerLocalidadPorIdDTO(id);
        model.addAttribute("localidad", localidad);
        return "detalleLocalidad";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarLocalidad(@PathVariable Long id) {
        localidadService.eliminarLocalidad(id);
        return "redirect:/localidades";
    }
}