package com.chat.chat.controller.user.dto; 

import com.chat.chat.model.Status;

public record UserDto(
    Long id,
    String username,
    String displayName,
    Status status
) {}