package com.server.cab.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Passengermodel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "org_id", nullable = false)
    private Orgmodel org;

    @ManyToOne
    @JoinColumn(name = "stop_id", nullable = false)
    private StopModel stop;

    private String fullName;
    private String phone;
    private String email;

    private LocalDateTime createdAt = LocalDateTime.now();
}
