package com.example.attendance.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import jakarta.validation.Valid;
import com.example.attendance.service.ProfesorService;
import com.example.attendance.dto.ProfesorRequest;
import com.example.attendance.dto.ProfesorResponse;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;



@RestController
@RequestMapping("/api/Profesor")
public class ProfesorController {

    @Autowired
    private ProfesorService profesorService; 
    
    @GetMapping("")
    public List<ProfesorResponse> getAllUser() {
        return profesorService.getAllUser();
    }

    @PostMapping("")
    public ResponseEntity<ProfesorResponse> createProfesor(@Valid @RequestBody ProfesorRequest dto) {
        ProfesorResponse response = profesorService.saveUser(dto);
        return new ResponseEntity<>(response,HttpStatus.CREATED);
    }
    
}
