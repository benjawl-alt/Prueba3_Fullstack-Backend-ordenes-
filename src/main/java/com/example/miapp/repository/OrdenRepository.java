// MIAPP-ORDENES/src/main/java/com/example/miapp/repository/OrdenRepository.java

package com.example.miapp.repository;

import com.example.miapp.model.OrdenModel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrdenRepository extends JpaRepository<OrdenModel, Long> {
    // Método para el panel Admin: Buscar todas las órdenes de un cliente específico
    List<OrdenModel> findByUserId(Long userId);
}