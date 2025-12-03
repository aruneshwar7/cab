package com.server.cab.service;

import com.server.cab.dto.UserReqDto;
import com.server.cab.dto.UserResDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {
    UserResDto createUser(UserReqDto dto);

    UserResDto getUserById(Long id);

    List<UserResDto> getAllUsers();
}
