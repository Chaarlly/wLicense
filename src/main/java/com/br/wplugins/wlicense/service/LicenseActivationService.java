package com.br.wplugins.wlicense.service;

import com.br.wplugins.wlicense.entity.LicenseActivation;

import java.util.List;

public interface LicenseActivationService {
    LicenseActivation findById(Long id);
    List<LicenseActivation> findAll();
    void delete(Long id);
}
