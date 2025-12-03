package com.server.cab.repo;

import com.server.cab.model.Orgmodel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Orgrepo extends JpaRepository<Orgmodel,Long> {
}
