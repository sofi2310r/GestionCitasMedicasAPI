package com.example.Citas.service;

import com.example.Citas.dto.CitaMedicaDTO;
import com.example.Citas.entity.CitaMedica;

import java.util.List;
import java.util.Optional;

public interface CitaMedicaService {
    CitaMedica registerCita(CitaMedica citaMedica);
    CitaMedica registerCitaDTO(CitaMedicaDTO citaMedicaDTO);
    List<CitaMedica> listCita();
    CitaMedica updateCita(String idCita, CitaMedica citaMedica);
    void deleteCita(String idCita);
    Optional <CitaMedica> findById(String idCita);
    List<CitaMedica> findCitaByPaciente(Long idPaciente);
    List<CitaMedica> findCitaByDoctor(Long idDoctor);
}
