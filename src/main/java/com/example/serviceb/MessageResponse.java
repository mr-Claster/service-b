package com.example.serviceb;

public record MessageResponse(String service, String message, String correlationId) {
}
