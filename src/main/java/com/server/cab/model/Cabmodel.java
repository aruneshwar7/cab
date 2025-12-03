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
public class Cabmodel {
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

    @Column(nullable = false, unique = true)
    private String cabNumber;

    private String model;

    private Integer capacity;

    @Column(nullable = false)
    private String status = "ACTIVE";   // default

    private LocalDateTime createdAt = LocalDateTime.now();

}
