package com.tanietravel.tanie_travel_backend.controller;

import com.tanietravel.tanie_travel_backend.dto.UserResponse;
import com.tanietravel.tanie_travel_backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/demo/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    public List<UserResponse> getActiveUsers() {
        return userService.getActiveUsers();
    }
}