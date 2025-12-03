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
@Table(name = "route")
public class Routemodel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ---- ORG JOIN ----
    @ManyToOne
    @JoinColumn(name = "org_id", nullable = false)
    private Orgmodel org;

    // ---- CREATED BY USER ----
    @ManyToOne
    @JoinColumn(name = "created_by", nullable = false)
    private Usermodel createdBy;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String fromLocation;

    @Column(nullable = false)
    private String toLocation;

    @Column(nullable = false)
    private String startTime;  // HH:mm or string

    @Column(nullable = false)
    private String endTime;

    private LocalDateTime createdAt = LocalDateTime.now();


}
