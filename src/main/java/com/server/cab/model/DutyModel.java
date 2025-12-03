package com.server.cab.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class DutyModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔗 Duty belongs to Org
    @ManyToOne
    @JoinColumn(name = "org_id", nullable = false)
    private Orgmodel org;

    // 🔗 Cab assigned
    @ManyToOne
    @JoinColumn(name = "cab_id", nullable = false)
    private Cabmodel cab;

    // 🔗 Route assigned
    @ManyToOne
    @JoinColumn(name = "route_id", nullable = false)
    private Routemodel route;

    // 🔗 Driver assigned (User)
    @ManyToOne
    @JoinColumn(name = "driver_id", nullable = false)
    private Usermodel driver;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private String status = "ACTIVE";

    // 🔗 Created By (Admin user)
    @ManyToOne
    @JoinColumn(name = "created_by", nullable = false)
    private Usermodel createdBy;

    private LocalDateTime createdAt = LocalDateTime.now();
}
