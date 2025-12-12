package com.example.Citas.dto;

import com.example.Citas.entity.Doctor;
import com.example.Citas.entity.Especialidad;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DoctorDTO {

    private String Nombre;
    private String tarjetaProfesional;
    private String Telefono;
    private String Correo;
    private String idEspecialidad;

    public Doctor toEntity(Especialidad especialidad){
        Doctor doctor = new Doctor();

        doctor.setNombre(this.Nombre);
        doctor.setTarjetaProfesional(this.tarjetaProfesional);
        doctor.setTelefono(this.Telefono);
        doctor.setCorreo(this.Correo);
        doctor.setEspecialidad(especialidad);

        return doctor;
    }
}
