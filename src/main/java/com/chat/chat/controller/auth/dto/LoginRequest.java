package com.chat.chat.controller.auth.dto;

public record LoginRequest(
        String username,
        String password) {
}
