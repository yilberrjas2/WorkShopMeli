package com.meli.workshop.service;

import com.meli.workshop.dtos.ProductoRequestDTO;
import com.meli.workshop.exception.ProductoDuplicadoException;
import com.meli.workshop.exception.ProductoNoEncontradoException;
import com.meli.workshop.model.Producto;
import com.meli.workshop.repository.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listarTodos() {
        return productoRepository.findAll();
    }

    public Producto buscarPorId(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNoEncontradoException("No existe un producto con id " + id));
    }

    public List<Producto> buscarPorNombre(String nombre) {
        return productoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    public Producto crear(ProductoRequestDTO dto) {
        if (productoRepository.existsByNombreIgnoreCase(dto.getNombre())) {
            throw new ProductoDuplicadoException("Ya existe un producto con el nombre: " + dto.getNombre());
        }

        Producto producto = new Producto();
        producto.setNombre(dto.getNombre());
        producto.setPrecio(dto.getPrecio());
        producto.setDescripcion(dto.getDescripcion());

        return productoRepository.save(producto);
    }

    public Producto actualizar(Long id, ProductoRequestDTO dto) {
        Producto existente = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNoEncontradoException("No existe un producto con id " + id));

        existente.setNombre(dto.getNombre());
        existente.setPrecio(dto.getPrecio());
        existente.setDescripcion(dto.getDescripcion());

        return productoRepository.save(existente);
    }

    public void eliminar(Long id) {
        Producto existente = productoRepository.findById(id)
                .orElseThrow(() -> new ProductoNoEncontradoException("No existe un producto con id " + id));

        productoRepository.delete(existente);
    }
}