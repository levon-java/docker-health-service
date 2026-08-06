package ru.otus.dockerhealth.dto;

public record HealthResponse(String status) {

    public static HealthResponse ok() {
        return new HealthResponse("OK");
    }
}