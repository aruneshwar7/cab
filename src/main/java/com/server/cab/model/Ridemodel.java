package com.server.cab.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Ridemodel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "org_id", nullable = false)
    private Orgmodel org;

    @ManyToOne
    @JoinColumn(name = "route_id", nullable = false)
    private Routemodel route;

    @ManyToOne
    @JoinColumn(name = "cab_id", nullable = false)
    private Cabmodel cab;

    @ManyToOne
    @JoinColumn(name = "driver_user_id", nullable = false)
    private Usermodel driver;

    private LocalDate rideDate;
    private String startTime;
    private String endTime;

    private String status = "STARTED";

    private LocalDateTime createdAt = LocalDateTime.now();
}
