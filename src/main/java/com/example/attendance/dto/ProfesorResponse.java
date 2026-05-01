package com.example.attendance.dto;

public class ProfesorResponse {
    private Long id;
    private String name;
    private String email;

    public ProfesorResponse(Long id, String nombre, String email) {
        this.id = id;
        this.name = nombre;
        this.email = email;
    }

    // Getters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
}
