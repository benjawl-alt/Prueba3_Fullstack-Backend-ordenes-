// MIAPP-ORDENES/src/main/java/com/example/miapp/model/OrdenModel.java

package com.example.miapp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonManagedReference; // Si fuera necesario, pero lo omitimos para simplicidad.

@Entity
@Table(name = "ordenes")
@Data
@NoArgsConstructor
public class OrdenModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId; 
    private String nombreCliente; 
    private Double total;
    private LocalDateTime fechaCompra = LocalDateTime.now(); 
    private String estado = "PENDIENTE"; 

    // Relación OneToMany con los ítems de esta orden
    @OneToMany(mappedBy = "orden", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrdenItemModel> items;

    // Campos de envío (datos que vienen del formulario de Checkout)
    private String calle;
    private String comuna;
    private String region;
    private String correoCliente;
}