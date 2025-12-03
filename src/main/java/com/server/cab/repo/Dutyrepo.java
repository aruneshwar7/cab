package com.server.cab.repo;

import com.server.cab.model.DutyModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface Dutyrepo extends JpaRepository<DutyModel,Long> {
}
