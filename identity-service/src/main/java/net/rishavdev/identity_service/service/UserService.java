package net.rishavdev.identity_service.service;

import net.rishavdev.identity_service.dto.UserDto;

public interface UserService {
    UserDto getUserByUsername(String username);
}
