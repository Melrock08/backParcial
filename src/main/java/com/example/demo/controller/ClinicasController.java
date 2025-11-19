package com.example.demo.controller;

import com.example.demo.dto.ClinicasDTO;
import com.example.demo.service.ClinicasService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/clinicas")
@RequiredArgsConstructor
public class ClinicasController {

     private final ClinicasService clinicasService;

    @PostMapping
    public ClinicasDTO crear(@RequestBody ClinicasDTO dto) {
        return clinicasService.crearClinica(dto);
    }

    @GetMapping("/{id}")
    public ClinicasDTO obtener(@PathVariable Long id) {
        return clinicasService.obtenerClinica(id);
    }

    @GetMapping
    public List<ClinicasDTO> listar() {
        return clinicasService.listarClinicas();
    }

    @PutMapping("/{id}")
    public ClinicasDTO actualizar(
            @PathVariable Long id,
            @RequestBody ClinicasDTO dto
    ) {
        return clinicasService.actualizarClinica(id, dto);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        clinicasService.eliminarClinica(id);
    }
    
}
