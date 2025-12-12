package com.example.Citas.controller;

import com.example.Citas.dto.CitaMedicaDTO;
import com.example.Citas.entity.CitaMedica;
import com.example.Citas.service.CitaMedicaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
public class CitaMedicaContoller {

    @Autowired
    private CitaMedicaService citaMedicaService;

    @PostMapping("/register")
    public ResponseEntity<?> registerCita(@RequestBody CitaMedica citaMedica){
        CitaMedica newCitaMedica = citaMedicaService.registerCita(citaMedica);
        return ResponseEntity.status(HttpStatus.CREATED).body(newCitaMedica);
    }

    @PostMapping("/registerDTO")
    public ResponseEntity<?> registerCitaDTO(@RequestBody CitaMedicaDTO citaMedicaDTO){
        CitaMedica newCitaMedica = citaMedicaService.registerCitaDTO(citaMedicaDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(newCitaMedica);
    }

    @GetMapping("/list")
    public ResponseEntity<List<CitaMedica>> listCitasMedicas(){
        List<CitaMedica> citaMedicas = citaMedicaService.listCita();
        return ResponseEntity.ok(citaMedicas);
    }

    @PutMapping("/update/{idCita}")
    public ResponseEntity<?> updateCita(@PathVariable String idCita, @RequestBody CitaMedica citaMedica){
        try {
            CitaMedica updateCita = new CitaMedica();
            updateCita.setFecha(citaMedica.getFecha());
            updateCita.setHora(citaMedica.getHora());
            updateCita.setMotivo(citaMedica.getMotivo());
            updateCita.setPaciente(citaMedica.getPaciente());
            updateCita.setDoctor(citaMedica.getDoctor());

            CitaMedica citaMedicaDB = citaMedicaService.updateCita(idCita, updateCita);
            return ResponseEntity.ok(citaMedicaDB);
        }catch (Exception exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

    @DeleteMapping("/delete/{idCita}")
    public ResponseEntity<?> deleteCita(@PathVariable String idCita){
        try {
            citaMedicaService.deleteCita(idCita);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }catch (Exception exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

    @GetMapping("/paciente/{idPaciente}")
    public ResponseEntity<List<CitaMedica>> listByIdPaciente(@PathVariable Long idPaciente){
        List<CitaMedica> citaMedicas = citaMedicaService.findCitaByPaciente(idPaciente);
        return ResponseEntity.ok(citaMedicas);
    }

    @GetMapping("/doctor/{idDoctor}")
    public ResponseEntity<List<CitaMedica>> listByDoctor(@PathVariable Long idDoctor){
        List<CitaMedica> citaMedicas = citaMedicaService.findCitaByDoctor(idDoctor);
        return ResponseEntity.ok(citaMedicas);
    }
}
