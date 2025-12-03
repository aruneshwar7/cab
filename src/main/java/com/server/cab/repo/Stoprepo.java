package com.server.cab.repo;

import com.server.cab.model.StopModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Stoprepo  extends JpaRepository<StopModel,Long> {
}
