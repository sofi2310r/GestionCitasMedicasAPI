package com.example.Citas.repository;

import com.example.Citas.entity.CitaMedica;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CitaMedicaRepository extends JpaRepository<CitaMedica, String> {

    List<CitaMedica> findByPacienteIdPaciente(Long pacienteId);
    List<CitaMedica> findByDoctorIdDoctor(Long idDoctor);
}
