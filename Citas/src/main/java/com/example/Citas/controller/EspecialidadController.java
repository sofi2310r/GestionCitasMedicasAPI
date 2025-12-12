package com.example.Citas.controller;

import com.example.Citas.entity.Especialidad;
import com.example.Citas.service.EspecialidadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/especialidad")
public class EspecialidadController {

    @Autowired
    private EspecialidadService especialidadService;

    @PostMapping("/register")
    public ResponseEntity<?> registerEspecialidad(@RequestBody Especialidad especialidad){
        Especialidad newEspecialidad = especialidadService.registerEspecialidad(especialidad);
        return ResponseEntity.status(HttpStatus.CREATED).body(newEspecialidad);
    }

    @GetMapping("/list")
    public ResponseEntity<List<Especialidad>> listEspecialidad(){
        List<Especialidad> especialidads = especialidadService.listEspecialidad();
        return ResponseEntity.ok(especialidads);
    }

        @GetMapping("/list/limit/{limit}")
        public ResponseEntity<List<Especialidad>> listEspecialidadLimit(
                @PathVariable Integer limit ){
            List<Especialidad> especialidads = especialidadService.listEspecialidadLimit(limit);
            return ResponseEntity.ok(especialidads);
        }

    @PutMapping("/update/{idEspecialidad}")
    public ResponseEntity<?> updateEspecialidad(@PathVariable String idEspecialidad, @RequestBody Especialidad especialidad){
        try {
            Especialidad updateEspecialidad = new Especialidad();

            updateEspecialidad.setNombre(especialidad.getNombre());
            updateEspecialidad.setDescripcion(especialidad.getDescripcion());

            Especialidad especialidadDB = especialidadService.updateEspecialidad(idEspecialidad, updateEspecialidad);
            return ResponseEntity.ok(especialidadDB);
        }catch (Exception exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }

    @DeleteMapping("/delete/{idEspecialidad}")
    public ResponseEntity<?> deleteEspecialidad(@PathVariable String idEspecialidad){
        try {
            especialidadService.deleteEspecialidad(idEspecialidad);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }catch (Exception exception){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exception.getMessage());
        }
    }
}
