package com.example.Citas.controller;

import com.example.Citas.entity.Paciente;
import com.example.Citas.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/paciente")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @PostMapping("/register")
    public ResponseEntity<?> registerPaciente(@RequestBody Paciente paciente){
        Paciente newPaciente = pacienteService.registerPaciente(paciente);
        return ResponseEntity.status(HttpStatus.CREATED).body(newPaciente);
    }

    @GetMapping("/list")
    public ResponseEntity<List<Paciente>> listPaciente(){
        List<Paciente> pacientes = pacienteService.listPaciente();
        return ResponseEntity.ok(pacientes);
    }

    @PutMapping("/update/{idPaciente}")
    public ResponseEntity<?> updatePaciente(@PathVariable Long idPaciente, @RequestBody Paciente paciente){
        try {
            Paciente updatePaciente = new Paciente();
            updatePaciente.setNombre(paciente.getNombre());
            updatePaciente.setDocumento(paciente.getDocumento());
            updatePaciente.setTelefono(paciente.getTelefono());
            updatePaciente.setCorreo(paciente.getCorreo());
            updatePaciente.setDireccion(paciente.getDireccion());

            Paciente pacienteDB = pacienteService.updatePaciente(idPaciente, updatePaciente);
            return ResponseEntity.ok(pacienteDB);
        } catch (Exception exception) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

    @DeleteMapping("/delete/{idPaciente}")
    public ResponseEntity<?> deletePaciente(@PathVariable Long idPaciente){
        try {
            pacienteService.deletePaciente(idPaciente);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }catch (Exception exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }
}
