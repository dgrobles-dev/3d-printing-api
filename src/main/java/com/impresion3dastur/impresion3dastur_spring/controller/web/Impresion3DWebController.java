package com.impresion3dastur.impresion3dastur_spring.controller.web;

import com.impresion3dastur.impresion3dastur_spring.dto.Impresion3DDTO;
import com.impresion3dastur.impresion3dastur_spring.model.Pedido;
import com.impresion3dastur.impresion3dastur_spring.service.Impresion3DService;
import com.impresion3dastur.impresion3dastur_spring.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/impresiones3d")
public class Impresion3DWebController {

    private final Impresion3DService impresion3DService;
    private final PedidoService pedidoService;

    @Autowired
    public Impresion3DWebController(Impresion3DService impresion3DService, PedidoService pedidoService) {
        this.impresion3DService = impresion3DService;
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public String listarImpresiones(Model model) {
        List<Impresion3DDTO> impresiones = impresion3DService.obtenerTodasLasImpresionesDTO();
        model.addAttribute("impresiones", impresiones);
        return "listaImpresiones3D";
    }

    @GetMapping("/crear")
    public String mostrarFormularioCrearImpresion(Model model) {
        model.addAttribute("impresion3D", new Impresion3DDTO());
        List<Pedido> pedidos = pedidoService.findAllPedidos();
        model.addAttribute("pedidos", pedidos);
        return "crearImpresion3D";
    }

    @PostMapping("/guardar")
    public String guardarImpresion(@ModelAttribute Impresion3DDTO impresion3DDTO) {
        impresion3DService.crearImpresion(impresion3DDTO);
        return "redirect:/impresiones3d";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditarImpresion(@PathVariable Long id, Model model) {
        Impresion3DDTO impresion3D = impresion3DService.obtenerImpresionPorIdDTO(id);
        model.addAttribute("impresion3D", impresion3D);
        List<Pedido> pedidos = pedidoService.findAllPedidos();
        model.addAttribute("pedidos", pedidos);
        return "editarImpresion3D";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarImpresion(@PathVariable Long id, @ModelAttribute Impresion3DDTO impresion3DDTO) {
        impresion3DService.actualizarImpresion(id, impresion3DDTO);
        return "redirect:/impresiones3d";
    }

    @GetMapping("/detalle/{id}")
    public String mostrarDetalleImpresion(@PathVariable Long id, Model model) {
        Impresion3DDTO impresion3D = impresion3DService.obtenerImpresionPorIdDTO(id);
        model.addAttribute("impresion3D", impresion3D);
        return "detalleImpresion3D";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarImpresion(@PathVariable Long id) {
        impresion3DService.eliminarImpresion(id);
        return "redirect:/impresiones3d";
    }
}
