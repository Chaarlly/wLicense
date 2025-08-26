package com.br.wplugins.wlicense.repository;

import com.br.wplugins.wlicense.entity.License;
import com.br.wplugins.wlicense.entity.LicenseActivation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LicenseActivationRepository extends JpaRepository<LicenseActivation, Long> {
    List<LicenseActivation> findByLicense(License license);
}