package com.example.Citas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.util.TypeCollector;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CitaMedica {
    @Id
    @Column(name = "idCita", nullable = false, length = 100)
    private String idCita;

    @ManyToOne
    @JoinColumn(name = "IdPaciente", referencedColumnName = ("idPaciente"), nullable = false)
    private Paciente paciente;

    @ManyToOne
    @JoinColumn(name = "IdDoctor", referencedColumnName = ("idDoctor"), nullable = false)
    private Doctor doctor;

    @Column(name = "fecha", nullable = false, length = 100)
    private String Fecha;

    @Column(name = "hora", nullable = false, length = 100)
    private String Hora;

    @Column(name = "motivo", nullable = false, length = 100)
    private String Motivo;

}
