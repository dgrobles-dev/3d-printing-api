package com.impresion3dastur.impresion3dastur_spring.service;

import com.impresion3dastur.impresion3dastur_spring.dto.Impresion3DDTO;
import com.impresion3dastur.impresion3dastur_spring.model.Impresion3D;
import com.impresion3dastur.impresion3dastur_spring.model.Pedido;
import com.impresion3dastur.impresion3dastur_spring.repository.Impresion3DRepository;
import com.impresion3dastur.impresion3dastur_spring.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service // Esta anotación es crucial; asegura que Spring reconozca esta clase como un componente de servicio
public class Impresion3DService {

    private final Impresion3DRepository impresion3DRepository;
    private final PedidoRepository pedidoRepository;

    @Autowired // Esta anotación asegura que Spring inyecte las dependencias necesarias
    public Impresion3DService(Impresion3DRepository impresion3DRepository, PedidoRepository pedidoRepository) {
        this.impresion3DRepository = impresion3DRepository;
        this.pedidoRepository = pedidoRepository;
    }

    // Métodos CRUD

    public List<Impresion3DDTO> obtenerTodasLasImpresionesDTO() {
        List<Impresion3D> impresiones = impresion3DRepository.findAll();
        return impresiones.stream()
                .map(Impresion3DDTO::new)
                .collect(Collectors.toList());
    }

    public Impresion3DDTO obtenerImpresionPorIdDTO(Long id) {
        Impresion3D impresion3D = impresion3DRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Impresion3D no encontrada con ID: " + id));
        return new Impresion3DDTO(impresion3D);
    }

    public Impresion3DDTO crearImpresion(Impresion3DDTO impresion3dDTO) {
        Impresion3D impresion3D = impresion3dDTO.toEntity();
        // Buscar el pedido por el ID proporcionado
        Pedido pedido = pedidoRepository.findById(impresion3dDTO.getPedidoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado con ID: " + impresion3dDTO.getPedidoId()));
        impresion3D.setPedido(pedido);
        Impresion3D nuevaImpresion = impresion3DRepository.save(impresion3D);
        return new Impresion3DDTO(nuevaImpresion);
    }

    public Impresion3DDTO actualizarImpresion(Long id, Impresion3DDTO impresion3dDTO) {
        Impresion3D impresionExistente = impresion3DRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Impresion3D no encontrada con ID: " + id));

        impresionExistente.setImpresion(impresion3dDTO.getImpresion());
        impresionExistente.setDescripcion(impresion3dDTO.getDescripcion());
        impresionExistente.setMaterial(impresion3dDTO.getMaterial());
        impresionExistente.setColor(impresion3dDTO.getColor());
        impresionExistente.setDimensiones(impresion3dDTO.getDimensiones());
        impresionExistente.setPrecio(impresion3dDTO.getPrecio());

        // Buscar y asignar el pedido
        Pedido pedido = pedidoRepository.findById(impresion3dDTO.getPedidoId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado con ID: " + impresion3dDTO.getPedidoId()));
        impresionExistente.setPedido(pedido);

        Impresion3D impresionActualizada = impresion3DRepository.save(impresionExistente);
        return new Impresion3DDTO(impresionActualizada);
    }

    public void eliminarImpresion(Long id) {
        impresion3DRepository.deleteById(id);
    }

    // Métodos personalizados
    public Impresion3DDTO obtenerImpresionPorNombreDTO(String impresionNombre) {
        Impresion3D impresion3D = impresion3DRepository.findByImpresion(impresionNombre)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Impresion3D no encontrada con nombre: " + impresionNombre));
        return new Impresion3DDTO(impresion3D);
    }

    public List<Impresion3DDTO> obtenerImpresionesPorMaterialDTO(String material) {
        List<Impresion3D> impresiones = impresion3DRepository.findByMaterial(material);
        return impresiones.stream()
                .map(Impresion3DDTO::new)
                .collect(Collectors.toList());
    }

    public List<Impresion3DDTO> obtenerImpresionesPorPrecioMenorOIgualDTO(Double precioMaximo) {
        List<Impresion3D> impresiones = impresion3DRepository.findByPrecioLessThanEqual(precioMaximo);
        return impresiones.stream()
                .map(Impresion3DDTO::new)
                .collect(Collectors.toList());
    }
}