package com.br.wplugins.wlicense.controller;

import com.br.wplugins.wlicense.entity.LicenseActivation;
import com.br.wplugins.wlicense.service.LicenseActivationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/activations")
@RequiredArgsConstructor
public class LicenseActivationController {

    private final LicenseActivationService activationService;

    @GetMapping
    public ResponseEntity<List<LicenseActivation>> getAllActivations() {
        return ResponseEntity.ok(activationService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LicenseActivation> getActivation(@PathVariable Long id) {
        return ResponseEntity.ok(activationService.findById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteActivation(@PathVariable Long id) {
        activationService.delete(id);
        return ResponseEntity.ok("Ativação removida");
    }
}
