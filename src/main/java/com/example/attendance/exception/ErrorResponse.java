package com.example.attendance.exception;

import java.util.Map;

public class ErrorResponse {

    private String error;
    private Map<String, String> detalles;

    public ErrorResponse(String error, Map<String, String> detalles) {
        this.error = error;
        this.detalles = detalles;
    }

    public String getError() {
        return error;
    }

    public Map<String, String> getDetalles() {
        return detalles;
    }
}