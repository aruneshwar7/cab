package com.server.cab.repo;

import com.server.cab.model.Orgmodel;
import com.server.cab.model.Routemodel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface Routerepo extends JpaRepository<Routemodel,Long> {
    List<Routemodel> findByOrg(Orgmodel org);
}
