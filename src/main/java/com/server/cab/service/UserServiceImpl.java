package com.server.cab.service;

import com.server.cab.dto.UserReqDto;
import com.server.cab.dto.UserResDto;
import com.server.cab.model.Usermodel;
import com.server.cab.repo.Userrepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private final Userrepo userRepo;

    public UserServiceImpl(Userrepo userRepo) {
        this.userRepo = userRepo;
    }

    private UserResDto toRes(Usermodel user) {
        UserResDto res = new UserResDto();
        res.setId(user.getId());
        res.setFullName(user.getFullName());
        res.setEmail(user.getEmail());
        res.setPhone(user.getPhone());
        return res;
    }

    @Override
    public UserResDto createUser(UserReqDto dto) {
        Usermodel user = new Usermodel();
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());

        userRepo.save(user);

        return toRes(user);
    }

    @Override
    public UserResDto getUserById(Long id) {
        Usermodel user = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return toRes(user);
    }


    @Override
    public List<UserResDto> getAllUsers() {
        return userRepo.findAll()
                .stream()
                .map(this::toRes)
                .collect(Collectors.toList());
    }
}
