// MIAPP-ORDENES/src/main/java/com/example/miapp/model/OrdenItemModel.java

package com.example.miapp.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor; // Añadido para mejor práctica
import com.fasterxml.jackson.annotation.JsonIgnore; // Importar

@Entity
@Table(name = "orden_items")
@Data
@NoArgsConstructor
@AllArgsConstructor // Incluir constructor con todos los argumentos
public class OrdenItemModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Clave foránea que apunta a la orden principal
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "orden_id", nullable = false)
    @JsonIgnore // <--- ¡SOLUCIÓN! Evita la recursión infinita en JSON.
    private OrdenModel orden;

    // ID del auto comprado (del microservicio de Autos)
    private Long autoId; 

    private String marcaModelo; 
    private Double precioUnitario;
    private Integer cantidad;
}