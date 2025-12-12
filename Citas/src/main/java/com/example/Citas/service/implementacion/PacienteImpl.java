package com.example.Citas.service.implementacion;

import com.example.Citas.entity.Paciente;
import com.example.Citas.repository.PacienteRepository;
import com.example.Citas.service.PacienteService;
import lombok.SneakyThrows;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteImpl implements PacienteService {
    @Autowired
    private PacienteRepository pacienteRepository;

    @Override
    public Paciente registerPaciente(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }


    @Override
    public List<Paciente> listPaciente() {
        return pacienteRepository.findAll();
    }

    @SneakyThrows
    @Override
    public Paciente updatePaciente(Long idPaciente, Paciente paciente) {
        Paciente pacienteExisting = pacienteRepository.findById(idPaciente)
                .orElseThrow(()-> new Exception("Paciente con el ID " + idPaciente + " no encontrado"));

        pacienteExisting.setNombre(paciente.getNombre());
        pacienteExisting.setDocumento(paciente.getDocumento());
        pacienteExisting.setTelefono(paciente.getTelefono());
        pacienteExisting.setCorreo(paciente.getCorreo());
        pacienteExisting.setDireccion(paciente.getDireccion());

        return pacienteRepository.save(pacienteExisting);
    }

    @SneakyThrows
    @Override
    public void deletePaciente(Long idPaciente) {
        Paciente pacienteExisting = pacienteRepository.findById(idPaciente)
                .orElseThrow(() -> new Exception("Paciente con el Id " + idPaciente + " no encontrado"));
        pacienteRepository.deleteById(idPaciente);
    }

    @Override
    public Optional<Paciente> findById(Long idPaciente) {
        return pacienteRepository.findById(idPaciente);
    }

}
