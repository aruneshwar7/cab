package com.server.cab.service;


import com.server.cab.dto.LoginReqDto;
import com.server.cab.dto.LoginResDto;
import com.server.cab.dto.SignupReqDto;
import com.server.cab.jwt.JwtUtils;
import com.server.cab.model.Orgmodel;
import com.server.cab.model.Usermodel;
import com.server.cab.repo.Userrepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private   Userrepo userRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;
    public void signup(SignupReqDto dto) {

        Usermodel user = new Usermodel();
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        userRepo.save(user);

    }


    public LoginResDto login(LoginReqDto dto) {

        Usermodel user = userRepo.findByEmail(dto.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if ( !(dto.getPassword().matches(user.getPassword() ))) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtUtils.generateToken(user);

        return new LoginResDto(token);
    }

}
