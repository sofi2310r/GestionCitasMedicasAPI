package com.example.Citas.service;

import com.example.Citas.entity.Paciente;

import java.util.List;
import java.util.Optional;

public interface PacienteService {
    Paciente registerPaciente(Paciente paciente);
    List<Paciente> listPaciente();
    Paciente updatePaciente(Long idPaciente, Paciente paciente);
    void deletePaciente(Long idPaciente);
    Optional<Paciente> findById(Long idPaciente);
}
