package com.server.cab.repo;

import com.server.cab.model.Cabmodel;
import com.server.cab.model.Orgmodel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Cabrepo extends JpaRepository<Cabmodel,Long> {

    boolean existsByCabNumber(String cabNumber);
    List<Cabmodel> findByOrg(Orgmodel org);
}
