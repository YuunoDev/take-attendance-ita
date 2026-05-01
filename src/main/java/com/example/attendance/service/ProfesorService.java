package com.example.attendance.service;

import com.example.attendance.dto.ProfesorRequest;
import com.example.attendance.models.Profesor;
import com.example.attendance.repository.ProfesorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import com.example.attendance.dto.ProfesorRequest;
import com.example.attendance.dto.ProfesorResponse;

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

    private ProfesorResponse toResponse(Profesor p) {
        return new ProfesorResponse(
                p.getId(),
                p.getNombre(),
                p.getEmail()
        );
    }

    public ProfesorResponse getAllUserById(Long id) {
        Profesor p = profesorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return toResponse(p);
    }

    public List<ProfesorResponse> getAllUser() {
        return profesorRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public ProfesorResponse saveUser(ProfesorRequest dto) {
        Profesor p = toEntity(dto);
        p.setPassword(passwordEncoder.encode(dto.getPassword())); // encriptado 
        return toResponse(profesorRepository.save(p));
    }

}
