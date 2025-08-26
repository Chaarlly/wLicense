package com.br.wplugins.wlicense.service.impl;

import com.br.wplugins.wlicense.entity.LicenseActivation;
import com.br.wplugins.wlicense.repository.LicenseActivationRepository;
import com.br.wplugins.wlicense.service.LicenseActivationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LicenseActivationServiceImpl implements LicenseActivationService {

    private final LicenseActivationRepository activationRepository;

    @Override
    public LicenseActivation findById(Long id) {
        return activationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ativação não encontrada"));
    }

    @Override
    public List<LicenseActivation> findAll() {
        return activationRepository.findAll();
    }

    @Override
    public void delete(Long id) {
        activationRepository.deleteById(id);
    }
}
