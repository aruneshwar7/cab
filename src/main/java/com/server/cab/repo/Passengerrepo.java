package com.server.cab.repo;

import com.server.cab.model.Passengermodel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Passengerrepo  extends JpaRepository<Passengermodel,Long> {

}
