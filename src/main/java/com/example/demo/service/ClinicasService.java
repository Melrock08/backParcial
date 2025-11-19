package com.example.demo.service;

import com.example.demo.dto.ClinicasDTO;
import com.example.demo.model.Clinicas;
import com.example.demo.repository.ClinicasRepository;
import lombok.RequiredArgsConstructor;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class ClinicasService {

    private final ClinicasRepository clinicasRepository;
    private final ModelMapper modelMapper;

    public ClinicasDTO crearClinica(ClinicasDTO dto) {
        Clinicas clinica = modelMapper.map(dto, Clinicas.class);
        clinicasRepository.save(clinica);
        return modelMapper.map(clinica, ClinicasDTO.class);
    }

    public ClinicasDTO obtenerClinica(Long id) {
        Clinicas clinica = clinicasRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Clínica no encontrada"));
        return modelMapper.map(clinica, ClinicasDTO.class);
    }

    public List<ClinicasDTO> listarClinicas() {
        return clinicasRepository.findAll()
                .stream()
                .map(c -> modelMapper.map(c, ClinicasDTO.class))
                .collect(Collectors.toList());
    }

    public ClinicasDTO actualizarClinica(Long id, ClinicasDTO dto) {
        Clinicas clinica = clinicasRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Clínica no encontrada"));

        modelMapper.map(dto, clinica);
        clinicasRepository.save(clinica);

        return modelMapper.map(clinica, ClinicasDTO.class);
    }

    public void eliminarClinica(Long id) {
        clinicasRepository.deleteById(id);
    }

    
}
