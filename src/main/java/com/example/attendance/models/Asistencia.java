package com.example.attendance.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(
        name = "asistencia",
        uniqueConstraints = @UniqueConstraint(columnNames = {"alumno_id", "materia_id", "fecha"})
)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Asistencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "alumno_id", nullable = false)
    private Alumno alumno;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "materia_id", nullable = false)
    private Materia materia;

    private LocalDate fecha;

    @Enumerated(EnumType.STRING)
    private Estado estado;

    public enum Estado {
        PRESENTE, FALTA, RETARDO
    }
}