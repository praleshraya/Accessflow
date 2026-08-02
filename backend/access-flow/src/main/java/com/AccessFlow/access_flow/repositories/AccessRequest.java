package com.AccessFlow.access_flow.repositories;

import com.AccessFlow.access_flow.enums.RequestStatus;
import com.AccessFlow.access_flow.models.ApplicationRole;
import com.AccessFlow.access_flow.models.BaseEntity;
import com.AccessFlow.access_flow.models.User;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "access_requests")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AccessRequest extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "requester_id", nullable = false)
    private User requester;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "application_role_id", nullable = false)
    private ApplicationRole requestedRole;

    @Column(nullable = false, length = 1000)
    private String businessJustification;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 60)
    private RequestStatus status;

    private LocalDateTime submittedAt;

    private LocalDateTime completedAt;

    @Column(length = 1000)
    private String decisionReason;

    @Version
    private Long version;
}
