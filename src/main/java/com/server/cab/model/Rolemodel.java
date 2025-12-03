package com.server.cab.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "role")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Rolemodel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String roleName;

    // ---- USER JOIN ----
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Usermodel user;

    // ---- ORG JOIN ----
    @ManyToOne
    @JoinColumn(name = "org_id", nullable = false)
    private Orgmodel org;



    private LocalDateTime createdAt = LocalDateTime.now();

}
