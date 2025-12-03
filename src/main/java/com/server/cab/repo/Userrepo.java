package com.server.cab.repo;

import com.server.cab.model.Usermodel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface Userrepo extends JpaRepository<Usermodel, Long> {
    Optional<Usermodel> findByFullName(String fullName);
    Optional<Usermodel> findByEmail(String fullName);
}
