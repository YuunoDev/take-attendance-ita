package com.example.attendance.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "materias")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Materia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;

    @ManyToMany(mappedBy = "materias")
    @JsonIgnore
    private List<Profesor> profesores = new ArrayList<>();

    @ManyToMany(mappedBy = "materias")
    @JsonIgnore
    private List<Grupo> grupos = new ArrayList<>();
}
