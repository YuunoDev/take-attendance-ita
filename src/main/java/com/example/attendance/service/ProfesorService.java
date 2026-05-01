package com.example.attendance.service;

import com.example.attendance.dto.ProfesorRequest;
import com.example.attendance.models.Profesor;
import com.example.attendance.repository.ProfesorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collector;

import com.example.attendance.dto.ProfesorRequest;

@Service
public class ProfesorService {

    @Autowired
    private ProfesorRepository profesorRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    private Profesor toEntity(ProfesorRequest dto){
        Profesor p = new Profesor();
        p.setEmail(dto.getEmail());
        p.setNombre(dto.getNombre());
        return p;
    }
}
