package com.server.cab.controller;

import com.server.cab.dto.UserReqDto;
import com.server.cab.dto.UserResDto;
import com.server.cab.service.UserService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public UserResDto create(@RequestBody UserReqDto dto) {
        return userService.createUser(dto);
    }

    @GetMapping("/{id}")
    public UserResDto getById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<UserResDto> list() {
        Authentication a = SecurityContextHolder.getContext().getAuthentication();
        System.out.println("AUTH IS NULL? " + (a == null));
        System.out.println("isAuthenticated: " + (a != null && a.isAuthenticated()));
        System.out.println("principal: " + (a == null ? "null" : a.getPrincipal()));
        System.out.println("authorities: " + (a == null ? "null" : a.getAuthorities()));
        return userService.getAllUsers();
    }
    @GetMapping("/drivers" )
    @PreAuthorize("hasRole('ADMIN') or hasRole('DRIVER')" )
    public String getAllDrivers() {
        return "List of all drivers";
    }

}
