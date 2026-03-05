package com.impresion3dastur.impresion3dastur_spring.controller.web;

import com.impresion3dastur.impresion3dastur_spring.dto.PedidoDTO;
import com.impresion3dastur.impresion3dastur_spring.service.ClienteService;
import com.impresion3dastur.impresion3dastur_spring.service.PedidoService;
import com.impresion3dastur.impresion3dastur_spring.service.TiendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
@RequestMapping("/pedidos")
public class PedidoWebController {

    @Autowired
    private PedidoService pedidoService;

    @Autowired
    private ClienteService clienteService;

    @Autowired
    private TiendaService tiendaService;

    /**
     * Muestra la lista de todos los pedidos.
     * @param model El modelo para pasar datos a la vista.
     * @return El nombre de la vista (listaPedidos.html).
     */
    @GetMapping
    public String getAllPedidos(Model model) {
        List<PedidoDTO> pedidos = pedidoService.obtenerTodosLosPedidosDTO();
        model.addAttribute("pedidos", pedidos);
        return "listaPedidos";
    }


    /**
     * Muestra el detalle de un pedido por su ID.
     * @param id El ID del pedido a mostrar.
     * @param model El modelo para pasar datos a la vista.
     * @return El nombre de la vista (detallePedido.html) o una redirección si no se encuentra.
     */
    @GetMapping("/detalle/{id}")
    public String getPedidoById(@PathVariable("id") Long id, Model model) {
        PedidoDTO pedido = pedidoService.obtenerPedidoPorIdDTO(id);
        if (pedido == null) {
            return "redirect:/pedidos?error=notfound";
        }
        model.addAttribute("pedido", pedido);
        return "detallePedido";
    }

    /**
     * Muestra el formulario para crear un nuevo pedido.
     * @param model El modelo para pasar datos a la vista.
     * @return El nombre de la vista (crearPedido.html).
     */
    @GetMapping("/crear")
    public String showCreateForm(Model model) {
        model.addAttribute("pedido", new PedidoDTO());
        model.addAttribute("clientes", clienteService.obtenerTodosLosClientes());
        model.addAttribute("tiendas", tiendaService.obtenerTodasLasTiendasDTO());
        return "crearPedido";
    }

    /**
     * Procesa el envío del formulario para crear un nuevo pedido.
     * @param pedidoDTO El objeto PedidoDTO con los datos del formulario.
     * @return Redirige a la lista de pedidos.
     */
    @PostMapping("/guardar")
    public String createPedido(@ModelAttribute("pedido") PedidoDTO pedidoDTO) {
        pedidoService.crearPedido(pedidoDTO);
        return "redirect:/pedidos";
    }

    /**
     * Muestra el formulario para editar un pedido existente.
     * @param id El ID del pedido a editar.
     * @param model El modelo para pasar datos a la vista.
     * @return El nombre de la vista (editarPedido.html) o una redirección si no se encuentra.
     */
    @GetMapping("/editar/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        PedidoDTO pedido = pedidoService.obtenerPedidoPorIdDTO(id);
        if (pedido == null) {
            return "redirect:/pedidos?error=notfound";
        }
        model.addAttribute("pedido", pedido);
        model.addAttribute("clientes", clienteService.obtenerTodosLosClientes());
        model.addAttribute("tiendas", tiendaService.obtenerTodasLasTiendasDTO());
        return "editarPedido";
    }

    /**
     * Procesa la actualización de un pedido existente.
     * @param id El ID del pedido a actualizar.
     * @param pedidoDTO El objeto PedidoDTO con los datos del formulario.
     * @return Redirige a la lista de pedidos.
     */
    @PostMapping("/actualizar/{id}")
    public String updatePedido(@PathVariable Long id, @ModelAttribute("pedido") PedidoDTO pedidoDTO) {
        pedidoService.actualizarPedido(id, pedidoDTO);
        return "redirect:/pedidos";
    }

    /**
     * Elimina un pedido por su ID.
     * @param id El ID del pedido a eliminar.
     * @return Redirige a la lista de pedidos.
     */
    @GetMapping("/eliminar/{id}")
    public String deletePedido(@PathVariable Long id) {
        pedidoService.eliminarPedido(id);
        return "redirect:/pedidos";
    }
}
