package com.example.demo.model;

import java.time.LocalDate;
import jakarta.persistence.*;
import lombok.*;


@Entity 
@Table(name= "Clinicas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Clinicas {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long identificador;

    private String nombre;
    private String direccion;
    private long cantidadCamas;
    private long telefono;
    private String ciudad;
    private LocalDate fechaCreacion;

}