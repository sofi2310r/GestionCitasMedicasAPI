package com.example.Citas.controller;

import com.example.Citas.dto.DoctorDTO;
import com.example.Citas.entity.Doctor;
import com.example.Citas.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctores")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @PostMapping("/register")
    public ResponseEntity<?> registerDoctor(@RequestBody Doctor doctor){
        Doctor newDoctor = doctorService.registerDoctor(doctor);
        return ResponseEntity.status(HttpStatus.CREATED).body(newDoctor);
    }

    @PostMapping("/registerDTO")
    public ResponseEntity<?> registerDoctorDTO(@RequestBody DoctorDTO doctorDTO){
        Doctor newDoctor = doctorService.registerDoctorDTO(doctorDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(newDoctor);
    }

    @GetMapping("/list")
    public ResponseEntity<List<Doctor>> listDoctor(){
        List<Doctor> doctors = doctorService.listDoctor();
        return ResponseEntity.ok(doctors);
    }

    @PutMapping("/update/{idDoctor}")
    public ResponseEntity<?> updateDoctor(@PathVariable Long idDoctor, @RequestBody Doctor doctor){
        try {
            Doctor updateDoctor = new Doctor();
            updateDoctor.setIdDoctor(idDoctor);
            updateDoctor.setNombre(doctor.getNombre());
            updateDoctor.setTarjetaProfesional(doctor.getTarjetaProfesional());
            updateDoctor.setTelefono(doctor.getTelefono());
            updateDoctor.setCorreo(doctor.getCorreo());
            updateDoctor.setEspecialidad(doctor.getEspecialidad());

            Doctor doctorDB = doctorService.updateDoctor(idDoctor, updateDoctor);
            return ResponseEntity.ok(doctorDB);
        }catch (Exception exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

    @DeleteMapping("/delete/{idDoctor}")
    public ResponseEntity<?> deleteDoctor(@PathVariable Long idDoctor){
        try {
            doctorService.deleteDoctor(idDoctor);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }catch (Exception exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }
}
