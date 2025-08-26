package com.br.wplugins.wlicense.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "licenses")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class License {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String licenseKey;

    private Integer maxServers;

    @Column(nullable = false)
    private String status; // ACTIVE, REVOKED, BANNED

    @ManyToOne
    @JoinColumn(name = "plugin_id", nullable = false)
    @JsonBackReference
    private Plugin plugin;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    @JsonBackReference
    private User user;

    @PrePersist
    public void prePersist() {
        if (licenseKey == null || licenseKey.isEmpty()) {
            licenseKey = java.util.UUID.randomUUID().toString();
        }
    }
}
