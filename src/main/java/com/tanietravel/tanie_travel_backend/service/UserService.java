package com.tanietravel.tanie_travel_backend.service;

import com.tanietravel.tanie_travel_backend.dto.UserResponse;
import com.tanietravel.tanie_travel_backend.entity.User;
import com.tanietravel.tanie_travel_backend.mapper.UserMapper;
import com.tanietravel.tanie_travel_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Transactional(readOnly = true)
    public List<UserResponse> getActiveUsers() {
        List<User> users = userRepository.findByActiveTrueOrderByIdAsc();
        List<UserResponse> response = new ArrayList<>();

        for (User user : users) {
            response.add(userMapper.toResponse(user));
        }

        return response;
    }
}