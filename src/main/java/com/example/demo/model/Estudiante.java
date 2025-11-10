package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "TBL_ESTUDIANTES")
@Data
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_estudiantes")
    @SequenceGenerator(name = "seq_estudiantes", sequenceName = "SEQ_ESTUDIANTES", allocationSize = 1)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombres;

    @Column(nullable = false)
    private String apellidos;

    private String direccion;

    @Column(nullable = false)
    private int edad;

    private String ciudad;
    private String pais;
}
