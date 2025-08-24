package com.chat.chat.controller.user.dto;

import java.util.List;

public record UsersResponse(
    UserDto currentUser,
    List<UserDto> otherUsers
) {}
