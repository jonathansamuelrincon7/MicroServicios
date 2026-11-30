package com.adso.microservicios.pedidos_service.controller;

import com.adso.microservicios.pedidos_service.client.ProductoClient;
import com.adso.microservicios.pedidos_service.dto.ProductoDTO;
import com.adso.microservicios.pedidos_service.model.Pedido;
import com.adso.microservicios.pedidos_service.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProductoClient productoClient;

    @PostMapping
    public ResponseEntity<?> crearPedido(@RequestParam Long productoId, @RequestParam Integer cantidad) {
        System.out.println("--> [PEDIDOS-SERVICE] Consultando el producto " + productoId + " a productos-service...");
        
        try {
            ProductoDTO producto = productoClient.obtenerProductoPorId(productoId);
            
            Double total = producto.getPrecio() * cantidad;
            Pedido nuevoPedido = new Pedido(productoId, producto.getNombre(), cantidad, total);
            
            Pedido pedidoGuardado = pedidoRepository.save(nuevoPedido);
            return ResponseEntity.ok(pedidoGuardado);

        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: El producto no existe o el servicio de productos no responde.");
        }
    }
}