package com.server.cab.repo;

import com.server.cab.model.Rolemodel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface Rolerepo extends JpaRepository<Rolemodel,Long> {

    Optional<Rolemodel> findByUserIdAndOrgId(Long userId, Long orgId);
}
