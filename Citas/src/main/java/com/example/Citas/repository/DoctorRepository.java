package com.example.Citas.repository;

import com.example.Citas.entity.Doctor;
import com.example.Citas.entity.Especialidad;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    List<Doctor> findByEspecialidadIdEspecialidad(String idEspecialidad);
}
