// MIAPP-ORDENES/src/main/java/com/example/miapp/repository/OrdenItemRepository.java

package com.example.miapp.repository;

import com.example.miapp.model.OrdenItemModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrdenItemRepository extends JpaRepository<OrdenItemModel, Long> {
    // Sin métodos personalizados por ahora.
}