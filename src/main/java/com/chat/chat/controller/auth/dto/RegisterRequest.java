package com.chat.chat.controller.auth.dto;

public record RegisterRequest(
        String username,
        String password,
        String displayName) {
}
