package com.br.wplugins.wlicense.controller;

import com.br.wplugins.wlicense.dto.request.LicenseActivationRequestDTO;
import com.br.wplugins.wlicense.dto.request.LicenseRequestDTO;
import com.br.wplugins.wlicense.dto.request.LicenseValidationRequest;
import com.br.wplugins.wlicense.dto.response.LicenseValidationResponse;
import com.br.wplugins.wlicense.entity.License;
import com.br.wplugins.wlicense.entity.LicenseActivation;
import com.br.wplugins.wlicense.service.LicenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/licenses")
@RequiredArgsConstructor
public class LicenseController {

    private final LicenseService licenseService;

    @PostMapping
    public ResponseEntity<License> createLicense(@RequestBody LicenseRequestDTO dto) {
        return ResponseEntity.ok(
                licenseService.createLicense(dto.getUserId(), dto.getPluginId(), dto.getMaxServers(), dto.getStatus())
        );
    }

    @PostMapping("/{licenseId}/activate")
    public ResponseEntity<LicenseActivation> activateLicense(
            @PathVariable Long licenseId,
            @RequestBody LicenseActivationRequestDTO dto) {
        return ResponseEntity.ok(
                licenseService.activateLicense(licenseId, dto.getIp(), dto.getPort())
        );
    }

    @PostMapping("/{licenseId}/authorize-ip")
    public ResponseEntity<LicenseActivation> authorizeIp(
            @PathVariable Long licenseId,
            @RequestBody LicenseActivationRequestDTO dto) {
        return ResponseEntity.ok(
                licenseService.authorizeIp(licenseId, dto.getIp(), dto.getPort())
        );
    }

    @PostMapping("/validate")
    public ResponseEntity<LicenseValidationResponse> validateLicense(
            @RequestBody LicenseValidationRequest request) {
        return ResponseEntity.ok(
                licenseService.validateLicense(request.getLicenseKey(), request.getIp(), request.getPort())
        );
    }

    @GetMapping
    public ResponseEntity<List<License>> getAllLicenses() {
        return ResponseEntity.ok(licenseService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<License> getLicense(@PathVariable Long id) {
        return ResponseEntity.ok(licenseService.findById(id));
    }
}
