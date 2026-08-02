package com.AccessFlow.access_flow.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BusinessApplicationRepository extends JpaRepository {
boolean existsByNameIgnoreCase(String name);
}
