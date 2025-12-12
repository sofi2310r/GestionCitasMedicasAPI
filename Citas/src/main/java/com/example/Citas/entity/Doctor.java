package com.example.Citas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idDoctor")
    private Long idDoctor;

    @Column( name = "nombre", nullable = false, length = 100)
    private String Nombre;

    @Column(name = "tarjetaProfesional", nullable = false, length = 100)
    private String tarjetaProfesional;

    @Column(name = "telefono", nullable = false, length = 100)
    private String Telefono;

    @Column(name = "correo", nullable = false, length = 100)
    private String Correo;

    @ManyToOne
    @JoinColumn(name = "idEspecialidad", referencedColumnName = "idEspecialidad", nullable = false)
    private Especialidad especialidad;
}
