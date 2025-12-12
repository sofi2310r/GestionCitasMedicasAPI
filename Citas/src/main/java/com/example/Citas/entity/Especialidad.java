package com.example.Citas.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor

public class Especialidad{
    @Id
    @Column(name = "idEspecialidad", nullable = false, length = 100)
    private String idEspecialidad;

    @Column(name = "nombre", nullable = false, length = 100)
    private String Nombre;

    @Column(name = "descripcion", nullable = false, length = 100)
    private String Descripcion;
}
