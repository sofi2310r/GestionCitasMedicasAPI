package com.example.Citas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Paciente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPaciente")
    private Long  idPaciente;

    @Column(name = "nombre", nullable = false, length = 100)
    private String Nombre;

    @Column(name = "documento", nullable = false, length = 100)
    private String Documento;

    @Column(name = "telefono", nullable = false, length = 100)
    private String Telefono;

    @Column(name = "correo", length = 100)
    private String correo;

    @Column(name = "direccion", nullable = false, length = 100)
    private String direccion;
}
