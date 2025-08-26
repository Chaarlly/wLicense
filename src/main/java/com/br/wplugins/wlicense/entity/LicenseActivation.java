package com.br.wplugins.wlicense.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "license_activations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LicenseActivation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String ip;
    private Integer port;
    private LocalDateTime firstActivation;
    private LocalDateTime lastValidation;
    private String status; // ACTIVE, EXPIRED

    @ManyToOne
    @JoinColumn(name = "license_id")
    private License license;
}
