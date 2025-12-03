package com.server.cab.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class StopModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔗 Stop belongs to an Org
    @ManyToOne
    @JoinColumn(name = "org_id", nullable = false)
    private Orgmodel org;

    // 🔗 Stop belongs to a Route
    @ManyToOne
    @JoinColumn(name = "route_id", nullable = false)
    private Routemodel route;

    private String stopName;

    private Integer sequenceNo;   // stop order inside the route

    private Double latitude;

    private Double longitude;

    // 🔗 Created By (User)
    @ManyToOne
    @JoinColumn(name = "created_by", nullable = false)
    private Usermodel createdBy;

    private LocalDateTime createdAt = LocalDateTime.now();
}
