package com.example.Citas.service;

import com.example.Citas.entity.Especialidad;

import java.util.List;
import java.util.Optional;

public interface EspecialidadService {
    Especialidad registerEspecialidad(Especialidad especialidad);
    List<Especialidad> listEspecialidad();
    Especialidad updateEspecialidad(String idEspecialidad, Especialidad especialidad);
    void  deleteEspecialidad(String idEspecialidad);
    Optional<Especialidad> findById(String idEspecialidad);
    List<Especialidad> listEspecialidadLimit (Integer limit);
}
