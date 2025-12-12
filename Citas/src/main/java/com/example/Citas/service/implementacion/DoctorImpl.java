package com.example.Citas.service.implementacion;

import com.example.Citas.dto.DoctorDTO;
import com.example.Citas.entity.Doctor;
import com.example.Citas.entity.Especialidad;
import com.example.Citas.repository.DoctorRepository;
import com.example.Citas.repository.EspecialidadRepository;
import com.example.Citas.service.DoctorService;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorImpl implements DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private EspecialidadRepository especialidadRepository;

    @Override
    public Doctor registerDoctor(Doctor doctor) {
        String idEspecialidad = doctor.getEspecialidad().getIdEspecialidad();

        Especialidad especialidad = especialidadRepository.findById(idEspecialidad)
                .orElseThrow(() -> new RuntimeException("La especialidad no existe: " + idEspecialidad));

        doctor.setEspecialidad(especialidad);
        return doctorRepository.save(doctor);
    }

    @SneakyThrows
    @Override
    public Doctor registerDoctorDTO(DoctorDTO doctorDTO) {
        Especialidad especialidad = especialidadRepository.findById(doctorDTO.getIdEspecialidad())
                .orElseThrow(()-> new Exception("Especialidad con el Id " + doctorDTO.getIdEspecialidad() + " no encontrado"));
        return doctorRepository.save(doctorDTO.toEntity(especialidad));
    }

    @Override
    public List<Doctor> listDoctor() {
        return doctorRepository.findAll();
    }
    @SneakyThrows
    @Override
    public Doctor updateDoctor(Long idDoctor, Doctor doctor) {
        Doctor doctorExisting = doctorRepository.findById(idDoctor)
                .orElseThrow(() -> new Exception("Doctor con el Id " + idDoctor + " no encontrado"));

        doctorExisting.setNombre(doctor.getNombre());
        doctorExisting.setTarjetaProfesional(doctor.getTarjetaProfesional());
        doctorExisting.setTelefono(doctor.getTelefono());
        doctorExisting.setCorreo(doctor.getCorreo());
        doctorExisting.setEspecialidad(doctor.getEspecialidad());

        if (doctor.getEspecialidad() != null && doctor.getEspecialidad().getIdEspecialidad() !=null){
            String idEspecialiad = doctor.getEspecialidad().getIdEspecialidad();
            Especialidad especialidad = especialidadRepository.findById(idEspecialiad)
                    .orElseThrow(() -> new Exception("Especialidad con el id: " + idEspecialiad + " no encontrado"));
            doctorExisting.setEspecialidad(especialidad);
        }

        return doctorRepository.save(doctorExisting);
    }

    @SneakyThrows
    @Override
    public void deleteDoctor(Long idDoctor) {
        Doctor doctorExisting = doctorRepository.findById(idDoctor)
                .orElseThrow(() -> new Exception("Doctor con el Id " + idDoctor + " no encontrado"));
        doctorRepository.deleteById(idDoctor);
    }

    @Override
    public Optional<Doctor> findById(Long idDoctor) {
        return doctorRepository.findById(idDoctor);
    }
}
