package com.br.wplugins.wlicense.service;

import com.br.wplugins.wlicense.dto.response.LicenseValidationResponse;
import com.br.wplugins.wlicense.entity.License;
import com.br.wplugins.wlicense.entity.LicenseActivation;

import java.util.List;

public interface LicenseService {

    LicenseValidationResponse validateLicense(String licenseKey, String ip, Integer port);

    License createLicense(Long userId, Long pluginId, Integer maxServers, String status);

    License update(Long id, Integer maxServers, String status);

    LicenseActivation activateLicense(Long licenseId, String ip, Integer port);

    List<License> findAll();

    License findById(Long id);

    LicenseActivation authorizeIp(Long licenseId, String ip, Integer port);
}