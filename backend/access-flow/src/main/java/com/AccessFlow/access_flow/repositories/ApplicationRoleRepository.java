package com.AccessFlow.access_flow.repositories;


import com.AccessFlow.access_flow.models.ApplicationRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ApplicationRoleRepository extends JpaRepository<ApplicationRole, UUID> {
    List<ApplicationRole> findByApplicationId(UUID applicationId);
}

