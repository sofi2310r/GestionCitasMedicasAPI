package com.example.Citas.dto;

import com.example.Citas.entity.CitaMedica;
import com.example.Citas.entity.Doctor;
import com.example.Citas.entity.Paciente;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CitaMedicaDTO {
    private String idCita;
    private String Fecha;
    private String Hora;
    private String Motivo;
    private Long idPaciente;
    private Long idDoctor;

    public CitaMedica toEntity(Paciente paciente, Doctor doctor){
        CitaMedica citaMedica = new CitaMedica();

        citaMedica.setIdCita(this.idCita);
        citaMedica.setFecha(this.Fecha);
        citaMedica.setHora(this.Hora);
        citaMedica.setMotivo(this.Motivo);
        citaMedica.setPaciente(paciente);
        citaMedica.setDoctor(doctor);

        return citaMedica;
    }
}
