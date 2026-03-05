package com.impresion3dastur.impresion3dastur_spring.controller.web;

import com.impresion3dastur.impresion3dastur_spring.dto.ClienteDTO;
import com.impresion3dastur.impresion3dastur_spring.model.HistorialCliente;
import com.impresion3dastur.impresion3dastur_spring.service.ClienteService;
import com.impresion3dastur.impresion3dastur_spring.service.HistorialClienteService; // Nuevo: Importar el servicio de historial
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/clientes")
public class ClienteWebController {

    @Autowired
    private ClienteService clienteService;

    // Nuevo: Inyección del servicio de historial
    @Autowired
    private HistorialClienteService historialClienteService;

    @GetMapping
    public String getAllClientes(Model model) {
        List<ClienteDTO> clientes = clienteService.obtenerTodosLosClientes();
        model.addAttribute("clientes", clientes);
        return "listaClientes";
    }

    @GetMapping("/crear")
    public String mostrarFormularioCrearCliente(Model model) {
        model.addAttribute("cliente", new ClienteDTO());
        return "crearCliente";
    }

    @PostMapping("/guardar")
    public String guardarCliente(@ModelAttribute ClienteDTO clienteDTO) {
        clienteService.crearCliente(clienteDTO);
        return "redirect:/clientes";
    }

    @GetMapping("/detalle/{id}")
    public String getClienteById(@PathVariable("id") Long id, Model model) {
        ClienteDTO cliente = clienteService.obtenerClientePorId(id);
        if (cliente == null) {
            return "redirect:/clientes?error=notfound";
        }
        model.addAttribute("cliente", cliente);
        // Nuevo: Obtener el historial utilizando el ID del cliente
        List<HistorialCliente> historial = historialClienteService.obtenerHistorialPorClienteId(id);
        // Nuevo: Pasar el historial al modelo para que la vista pueda mostrarlo
        model.addAttribute("historialCliente", historial);
        return "detalleCliente";
    }

    @GetMapping("/editar/{id}")
    public String mostrarFormularioEditarCliente(@PathVariable("id") Long id, Model model) {
        ClienteDTO cliente = clienteService.obtenerClientePorId(id);
        if (cliente == null) {
            return "redirect:/clientes?error=notfound";
        }
        model.addAttribute("cliente", cliente);
        return "editarCliente";
    }

    @PostMapping("/actualizar/{id}")
    public String actualizarCliente(@PathVariable("id") Long id, @ModelAttribute ClienteDTO clienteDTO) {
        clienteService.actualizarCliente(id, clienteDTO);
        return "redirect:/clientes";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCliente(@PathVariable("id") Long id) {
        clienteService.eliminarCliente(id);
        return "redirect:/clientes";
    }

    @GetMapping("/buscar/avanzado")
    public String mostrarFormularioBuscarClientesAvanzado() {
        return "buscarClientesAvanzado";
    }

    @GetMapping("/buscar")
    public String buscarClientesAvanzado(
            @RequestParam(value = "nombreContenido", required = false) String nombreContenido,
            @RequestParam(value = "fechaLimitePedido", required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaLimitePedido,
            @RequestParam(value = "localidadContenido", required = false) String localidadContenido,
            Model model) {

        List<ClienteDTO> resultados;

        // Llama al método del servicio simplificado
        resultados = clienteService.obtenerClientesFiltradosComplicado(nombreContenido, fechaLimitePedido, localidadContenido);

        model.addAttribute("resultados", resultados);
        model.addAttribute("nombreContenido", nombreContenido);
        model.addAttribute("fechaLimitePedido", fechaLimitePedido);
        model.addAttribute("localidadContenido", localidadContenido);

        return "resultadosBusquedaClientes";
    }
}