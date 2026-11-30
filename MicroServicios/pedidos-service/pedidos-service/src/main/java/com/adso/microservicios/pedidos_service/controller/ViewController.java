package com.adso.microservicios.pedidos_service.controller;

import com.adso.microservicios.pedidos_service.client.ProductoClient;
import com.adso.microservicios.pedidos_service.dto.ProductoDTO;
import com.adso.microservicios.pedidos_service.model.Pedido;
import com.adso.microservicios.pedidos_service.repository.PedidoRepository;
import java.util.Collections;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ViewController {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private ProductoClient productoClient;

    @GetMapping("/")
    public String index(Model model) {
        // Enviar historial de pedidos registrados
        model.addAttribute("pedidos", pedidoRepository.findAll());

        // Consumir productos-service con Feign para poblar el desplegable
        try {
            List<ProductoDTO> productos = productoClient.obtenerTodosLosProductos();
            model.addAttribute("productos", productos);
        } catch (Exception e) {
            model.addAttribute("productos", Collections.emptyList());
        }

        return "index";
    }

    @PostMapping("/pedidos/guardar")
    public String guardarPedido(@RequestParam Long productoId, @RequestParam Integer cantidad) {
        ProductoDTO producto = productoClient.obtenerProductoPorId(productoId);

        if (producto != null) {
            Pedido pedido = new Pedido();
            pedido.setProductoId(producto.getId());
            pedido.setProductoNombre(producto.getNombre());
            pedido.setCantidad(cantidad);
            pedido.setTotal(producto.getPrecio() * cantidad);

            pedidoRepository.save(pedido);
        }

        return "redirect:/";
    }
}