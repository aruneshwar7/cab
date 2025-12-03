package com.server.cab.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Orgmodel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orgName;

    // user who created this org
    @ManyToOne
    @JoinColumn(name = "created_by")
    private Usermodel createdBy;

    private LocalDateTime createdAt = LocalDateTime.now();

}
