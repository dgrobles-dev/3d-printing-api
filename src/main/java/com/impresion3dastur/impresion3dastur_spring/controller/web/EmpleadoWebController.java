package com.impresion3dastur.impresion3dastur_spring.controller.web;

import com.impresion3dastur.impresion3dastur_spring.dto.EmpleadoDTO;
import com.impresion3dastur.impresion3dastur_spring.model.Tienda;
import com.impresion3dastur.impresion3dastur_spring.service.EmpleadoService;
import com.impresion3dastur.impresion3dastur_spring.service.TiendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/empleados")
public class EmpleadoWebController {

    private final EmpleadoService empleadoService;
    private final TiendaService tiendaService;

    @Autowired
    public EmpleadoWebController(EmpleadoService empleadoService, TiendaService tiendaService) {
        this.empleadoService = empleadoService;
        this.tiendaService = tiendaService;
    }

    @GetMapping
    public String listarEmpleados(Model model) {
        List<EmpleadoDTO> empleados = empleadoService.obtenerTodosLosEmpleados();
        model.addAttribute("empleados", empleados);
        return "listaEmpleados";
    }

    @GetMapping("/crear")
    public String mostrarFormularioCrearEmpleado(Model model) {
        model.addAttribute("empleado", new EmpleadoDTO());
        List<Tienda> tiendas = tiendaService.obtenerTodasLasTiendas();
        model.addAttribute("tiendas", tiendas);
        return "crearEmpleado";
    }

    @PostMapping("/guardar")
    public String guardarEmpleado(@ModelAttribute EmpleadoDTO empleadoDTO) {
        empleadoService.crearEmpleado(empleadoDTO);
        return "redirect:/empleados";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditarEmpleado(@PathVariable Long id, Model model) {
        EmpleadoDTO empleado = empleadoService.obtenerEmpleadoPorId(id);
        model.addAttribute("empleado", empleado);
        List<Tienda> tiendas = tiendaService.obtenerTodasLasTiendas();
        model.addAttribute("tiendas", tiendas);
        return "editarEmpleado";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarEmpleado(@PathVariable Long id, @ModelAttribute EmpleadoDTO empleadoDTO) {
        empleadoService.actualizarEmpleado(id, empleadoDTO);
        return "redirect:/empleados";
    }

    @GetMapping("/detalle/{id}")
    public String mostrarDetalleEmpleado(@PathVariable Long id, Model model) {
        EmpleadoDTO empleado = empleadoService.obtenerEmpleadoPorId(id);
        model.addAttribute("empleado", empleado);
        return "detalleEmpleado";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarEmpleado(@PathVariable Long id) {
        empleadoService.eliminarEmpleado(id);
        return "redirect:/empleados";
    }
}