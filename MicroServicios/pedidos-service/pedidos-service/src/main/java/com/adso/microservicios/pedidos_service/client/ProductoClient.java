package com.adso.microservicios.pedidos_service.client;

import com.adso.microservicios.pedidos_service.dto.ProductoDTO;
import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "productos-service", url = "http://localhost:8081/api/productos")
public interface ProductoClient {

    @GetMapping("/{id}")
    ProductoDTO obtenerProductoPorId(@PathVariable("id") Long id);

    @GetMapping
    List<ProductoDTO> obtenerTodosLosProductos();
}