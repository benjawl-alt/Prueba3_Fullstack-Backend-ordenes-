// MIAPP-ORDENES/src/main/java/com/example/miapp/controller/OrdenController.java

package com.example.miapp.controller;

import com.example.miapp.model.OrdenModel;
import com.example.miapp.repository.OrdenRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional; // Necesario para la transacción de guardado

import java.util.List;

@RestController
@RequestMapping("/api/ordenes")
@CrossOrigin(origins = "http://localhost:5173") 
public class OrdenController {

    private final OrdenRepository repo;

    public OrdenController(OrdenRepository repo) {
        this.repo = repo;
    }
    
    // --- 1. REGISTRAR UNA NUEVA ORDEN (POST) ---
    // Endpoint: POST http://localhost:8083/api/ordenes
    // Nota: El JSON de entrada debe incluir la lista de ítems.
    @PostMapping
    @Transactional
    public ResponseEntity<OrdenModel> createOrder(@RequestBody OrdenModel orden) {
        
        // 1. Vincular cada ítem a la orden principal antes de guardar
        if (orden.getItems() != null) {
            orden.getItems().forEach(item -> item.setOrden(orden));
        }

        try {
            // 2. Guardar la orden (Hibernate guarda los ítems automáticamente debido a CascadeType.ALL)
            OrdenModel newOrden = repo.save(orden);
            return new ResponseEntity<>(newOrden, HttpStatus.CREATED); // 201 Created
        } catch (Exception e) {
            System.err.println("Error al guardar orden: " + e.getMessage());
            return new ResponseEntity<>(null, HttpStatus.BAD_REQUEST); 
        }
    }
    
    // --- 2. OBTENER TODAS LAS ÓRDENES (PANEL ADMIN) ---
    // Endpoint: GET http://localhost:8083/api/ordenes
    @GetMapping
    public List<OrdenModel> getAllOrders() {
        return repo.findAll();
    }
    
    // --- 3. OBTENER ÓRDENES POR USUARIO (CLIENTE) ---
    // Endpoint: GET http://localhost:8083/api/ordenes/usuario/{userId}
    @GetMapping("/usuario/{userId}")
    public List<OrdenModel> getOrdersByUserId(@PathVariable Long userId) {
        return repo.findByUserId(userId);
    }
}