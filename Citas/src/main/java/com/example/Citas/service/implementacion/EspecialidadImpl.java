package com.example.Citas.service.implementacion;

import com.example.Citas.entity.Especialidad;
import com.example.Citas.repository.EspecialidadRepository;
import com.example.Citas.service.EspecialidadService;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EspecialidadImpl implements EspecialidadService {
    @Autowired
    private EspecialidadRepository especialidadRepository;

    @Override
    public Especialidad registerEspecialidad(Especialidad especialidad) {
        return especialidadRepository.save(especialidad);
    }

    @Override
    public List<Especialidad> listEspecialidad() {
        return especialidadRepository.findAll();
    }

    @SneakyThrows
    @Override
    public Especialidad updateEspecialidad(String idEspecialidad, Especialidad especialidad) {
        Especialidad especialidadExisting = especialidadRepository.findById(idEspecialidad)
                .orElseThrow(()-> new Exception("La especialidad con el Id " + idEspecialidad + " no encontrado"));

        especialidadExisting.setNombre(especialidad.getNombre());
        especialidadExisting.setDescripcion(especialidad.getDescripcion());
        return  especialidadRepository.save(especialidadExisting);
    }

    @SneakyThrows
    @Override
    public void deleteEspecialidad(String idEspecialidad) {
    Especialidad especialidadExisting = especialidadRepository.findById(idEspecialidad)
            .orElseThrow(()-> new Exception("La especialidad con el Id " + idEspecialidad + " no encontrado"));
    especialidadRepository.deleteById(idEspecialidad);
    }

    @Override
    public Optional<Especialidad> findById(String idEspecialidad) {
        return especialidadRepository.findById(idEspecialidad);
    }


    @Override
    public List<Especialidad> listEspecialidadLimit(Integer limit) {
        if (limit <= 0) return List.of();
        return especialidadRepository.findAll().stream().limit(limit).toList();
    }
}
