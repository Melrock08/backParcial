package com.example.demo.dto;

import java.time.LocalDate;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClinicasDTO {

    private Long identificador;
    private String nombre;
    private String direccion;
    private long cantidadCamas;
    private long telefono;
    private String ciudad;
    private LocalDate fechaCreacion;
 
}
