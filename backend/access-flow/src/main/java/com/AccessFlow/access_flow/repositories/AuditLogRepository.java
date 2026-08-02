package com.AccessFlow.access_flow.repositories;

import com.AccessFlow.access_flow.models.AuditLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AuditLogRepository extends JpaRepository<AuditLog, UUID> {
}
