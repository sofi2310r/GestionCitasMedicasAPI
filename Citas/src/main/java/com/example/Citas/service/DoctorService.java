package com.example.Citas.service;

import com.example.Citas.dto.DoctorDTO;
import com.example.Citas.entity.Doctor;
import com.example.Citas.entity.Especialidad;

import java.util.List;
import java.util.Optional;

public interface DoctorService {
    Doctor registerDoctor(Doctor doctor);
    Doctor registerDoctorDTO(DoctorDTO doctorDTO);
    List<Doctor> listDoctor();
    Doctor updateDoctor(Long idDoctor, Doctor doctor);
    void deleteDoctor(Long idDoctor);
    Optional<Doctor> findById(Long idDoctor);
}
