package com.chat.chat.controller.user;

import com.chat.chat.controller.user.dto.UserDto;
import com.chat.chat.controller.user.dto.UsersResponse;
import com.chat.chat.model.User;
import com.chat.chat.repository.UserRepository;
import com.chat.chat.model.SecurityUser;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserRepository userRepository;


    private UserDto convertToDto(User user) {
        return new UserDto(user.getId(), user.getUsername(), user.getDisplayName(), user.getStatus());
    }

    @GetMapping
    public ResponseEntity<UsersResponse> getUsers(
            @AuthenticationPrincipal SecurityUser loggedInUser 
    ) {
        List<User> allUsers = userRepository.findAll();
        UserDto currentUserDto = convertToDto(loggedInUser.getUser());

        List<UserDto> otherUsersDto = allUsers.stream()
                .filter(user -> !user.getId().equals(loggedInUser.getUser().getId())) 
                .map(this::convertToDto) 
                .collect(Collectors.toList());

        UsersResponse response = new UsersResponse(currentUserDto, otherUsersDto);
        return ResponseEntity.ok(response);
    }
}