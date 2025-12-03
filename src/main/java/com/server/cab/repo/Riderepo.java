package com.server.cab.repo;

import com.server.cab.model.Ridemodel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Riderepo extends JpaRepository<Ridemodel,Long> {
}
