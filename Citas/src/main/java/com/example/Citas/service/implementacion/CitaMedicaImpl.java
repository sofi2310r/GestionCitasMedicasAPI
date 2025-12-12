package com.example.Citas.service.implementacion;

import com.example.Citas.dto.CitaMedicaDTO;
import com.example.Citas.entity.CitaMedica;
import com.example.Citas.entity.Doctor;
import com.example.Citas.entity.Paciente;
import com.example.Citas.repository.CitaMedicaRepository;
import com.example.Citas.repository.DoctorRepository;
import com.example.Citas.repository.PacienteRepository;
import com.example.Citas.service.CitaMedicaService;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CitaMedicaImpl implements CitaMedicaService {

    @Autowired
    private CitaMedicaRepository citaMedicaRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public CitaMedica registerCita(CitaMedica citaMedica) {

        // VALIDACIONES
        if (citaMedica.getIdCita() == null || citaMedica.getIdCita().isEmpty()) {
            throw new RuntimeException("Debes enviar un idCita manualmente");
        }

        if (citaMedica.getPaciente() == null || citaMedica.getPaciente().getIdPaciente() == null) {
            throw new RuntimeException("Debes enviar un idPaciente dentro de paciente");
        }

        if (citaMedica.getDoctor() == null || citaMedica.getDoctor().getIdDoctor() == null) {
            throw new RuntimeException("Debes enviar un idDoctor dentro de doctor");
        }


        // OBTENER PACIENTE Y DOCTOR DESDE LA BASE DE DATOS
        Paciente paciente = pacienteRepository.findById(
                citaMedica.getPaciente().getIdPaciente()
        ).orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

        Doctor doctor = doctorRepository.findById(
                citaMedica.getDoctor().getIdDoctor()
        ).orElseThrow(() -> new RuntimeException("Doctor no encontrado"));


        // ASIGNAR OBJETOS COMPLETOS
        citaMedica.setPaciente(paciente);
        citaMedica.setDoctor(doctor);

        // GUARDAR
        return citaMedicaRepository.save(citaMedica);
    }



    @SneakyThrows
    @Override
    public CitaMedica registerCitaDTO(CitaMedicaDTO citaMedicaDTO) {
        Paciente paciente = pacienteRepository.findById(
                citaMedicaDTO.getIdPaciente()
        ).orElseThrow(()-> new RuntimeException("Paciente no existe"));

        Doctor doctor = doctorRepository.findById(
                citaMedicaDTO.getIdDoctor()
        ).orElseThrow(() -> new RuntimeException("Doctor no existe"));

        return citaMedicaRepository.save(citaMedicaDTO.toEntity(paciente, doctor));
    }

    @Override
    public List<CitaMedica> listCita() {
        return citaMedicaRepository.findAll();
    }

    @SneakyThrows
    @Override
    public CitaMedica updateCita(String idCita, CitaMedica citaMedica) {

        CitaMedica citaMedicaExisting = citaMedicaRepository.findById(idCita)
                .orElseThrow(() -> new Exception("La cita con el Id " + idCita + " no encontrado"));

        if (citaMedica.getPaciente() == null || citaMedica.getPaciente().getIdPaciente() == null) {
            throw new RuntimeException("Debes enviar un idPaciente dentro de paciente");
        }

        if (citaMedica.getDoctor() == null || citaMedica.getDoctor().getIdDoctor() == null) {
            throw new RuntimeException("Debes enviar un idDoctor dentro de doctor");
        }

        Paciente paciente = pacienteRepository.findById(
                citaMedica.getPaciente().getIdPaciente()
        ).orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

        Doctor doctor = doctorRepository.findById(
                citaMedica.getDoctor().getIdDoctor()
        ).orElseThrow(() -> new RuntimeException("Doctor no encontrado"));

        citaMedicaExisting.setFecha(citaMedica.getFecha());
        citaMedicaExisting.setHora(citaMedica.getHora());
        citaMedicaExisting.setMotivo(citaMedica.getMotivo());

        citaMedicaExisting.setPaciente(paciente);
        citaMedicaExisting.setDoctor(doctor);

        return citaMedicaRepository.save(citaMedicaExisting);
    }


    @SneakyThrows
    @Override
    public void deleteCita(String idCita) {
        CitaMedica citaMedicaExisting = citaMedicaRepository.findById(idCita)
                .orElseThrow(() -> new Exception("Cita con el Id " + idCita + " no encontrado"));
        citaMedicaRepository.deleteById(idCita);
    }

    @Override
    public Optional<CitaMedica> findById(String idCita) {
        return citaMedicaRepository.findById(idCita);
    }

    @Override
    public List<CitaMedica> findCitaByPaciente(Long idPaciente) {
        return citaMedicaRepository.findByPacienteIdPaciente(idPaciente);
    }

    @Override
    public List<CitaMedica> findCitaByDoctor(Long idDoctor) {
        return citaMedicaRepository.findByDoctorIdDoctor(idDoctor);
    }
}
