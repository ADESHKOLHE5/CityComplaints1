package com.mindspark.user_service.service;

import com.mindspark.user_service.Entity.User;
import com.mindspark.user_service.dto.UserDTO;

public interface UserService {
    User register(User user);
    String login(UserDTO dto);
}