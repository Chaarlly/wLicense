package com.br.wplugins.wlicense.service.impl;

import com.br.wplugins.wlicense.dto.response.LicenseValidationResponse;
import com.br.wplugins.wlicense.entity.License;
import com.br.wplugins.wlicense.entity.LicenseActivation;
import com.br.wplugins.wlicense.entity.Plugin;
import com.br.wplugins.wlicense.entity.User;
import com.br.wplugins.wlicense.repository.LicenseActivationRepository;
import com.br.wplugins.wlicense.repository.LicenseRepository;
import com.br.wplugins.wlicense.repository.PluginRepository;
import com.br.wplugins.wlicense.repository.UserRepository;
import com.br.wplugins.wlicense.service.LicenseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LicenseServiceImpl implements LicenseService {

    private final LicenseRepository licenseRepository;
    private final LicenseActivationRepository activationRepository;
    private final UserRepository userRepository;
    private final PluginRepository pluginRepository;

    @Override
    public LicenseValidationResponse validateLicense(String licenseKey, String ip, Integer port) {
        // 1️⃣ Busca a licença pelo código
        Optional<License> licenseOpt = licenseRepository.findAll().stream()
                .filter(l -> l.getLicenseKey().equals(licenseKey))
                .findFirst();

        if (licenseOpt.isEmpty()) {
            return new LicenseValidationResponse(false, "Licenca nao encontrada", 0);
        }

        License license = licenseOpt.get();

        // 2️⃣ Verifica se a licença está ativa
        if (!"ACTIVE".equals(license.getStatus())) {
            return new LicenseValidationResponse(false, "Licenca invalida", 0);
        }

        // 3️⃣ Pega todas as ativações da licença
        List<LicenseActivation> activations = activationRepository.findByLicense(license);

        // 4️⃣ Conta quantos servidores estão ativos
        long activeCount = activations.stream()
                .filter(a -> "ACTIVE".equals(a.getStatus()))
                .count();

        // 5️⃣ Verifica se existe ativação para este IP + porta
        Optional<LicenseActivation> existing = activations.stream()
                .filter(a -> a.getIp().equals(ip)
                        && a.getPort().equals(port)
                        && "ACTIVE".equals(a.getStatus()))
                .findFirst();

        if (existing.isPresent()) {
            // ✅ IP+porta já autorizado: atualiza última validação
            LicenseActivation activation = existing.get();
            activation.setLastValidation(LocalDateTime.now());
            activationRepository.save(activation);

            int remaining = license.getMaxServers() - (int) activeCount;
            return new LicenseValidationResponse(true, "Licenca validada", remaining);
        } else {
            // ❌ IP+porta não autorizado: retorna erro sem criar nova ativação
            return new LicenseValidationResponse(false,
                    "IP ou porta do servidor não autorizado",
                    license.getMaxServers() - (int) activeCount);
        }
    }

    @Override
    public License createLicense(Long userId, Long pluginId, Integer maxServers, String status) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        Plugin plugin = pluginRepository.findById(pluginId)
                .orElseThrow(() -> new RuntimeException("Plugin não encontrado"));

        String licenseKey = UUID.randomUUID().toString();

        License license = License.builder()
                .user(user)
                .plugin(plugin)
                .maxServers(maxServers)
                .status(status)
                .licenseKey(licenseKey)
                .build();

        return licenseRepository.save(license);
    }

    @Override
    public License update(Long id, Integer maxServers, String status) {
        License existing = licenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Licença não encontrada"));
        existing.setMaxServers(maxServers);
        existing.setStatus(status);
        return licenseRepository.save(existing);
    }

    @Override
    public LicenseActivation activateLicense(Long licenseId, String ip, Integer port) {
        License license = licenseRepository.findById(licenseId)
                .orElseThrow(() -> new RuntimeException("Licença não encontrada"));

        Optional<LicenseActivation> existing = activationRepository.findByLicense(license).stream()
                .filter(a -> a.getIp().equals(ip)
                        && a.getPort().equals(port)
                        && "ACTIVE".equals(a.getStatus()))
                .findFirst();

        if (existing.isPresent()) {
            LicenseActivation activation = existing.get();
            activation.setLastValidation(LocalDateTime.now());
            return activationRepository.save(activation);
        }

        throw new RuntimeException("IP ou porta do servidor não autorizado para ativação");
    }

    @Override
    public LicenseActivation authorizeIp(Long licenseId, String ip, Integer port) {
        License license = licenseRepository.findById(licenseId)
                .orElseThrow(() -> new RuntimeException("Licença não encontrada"));

        // ❗ Apenas crie a ativação se não ultrapassar o limite de maxServers
        List<LicenseActivation> activations = activationRepository.findByLicense(license);
        long activeCount = activations.stream()
                .filter(a -> "ACTIVE".equals(a.getStatus()))
                .count();

        if (activeCount >= license.getMaxServers()) {
            throw new RuntimeException("Limite de servidores atingido, não é possível autorizar novo IP");
        }

        LicenseActivation activation = LicenseActivation.builder()
                .license(license)
                .ip(ip)
                .port(port)
                .status("ACTIVE")
                .firstActivation(LocalDateTime.now())
                .lastValidation(LocalDateTime.now())
                .build();

        return activationRepository.save(activation);
    }

    @Override
    public List<License> findAll() {
        return licenseRepository.findAll();
    }

    @Override
    public License findById(Long id) {
        return licenseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Licença não encontrada"));
    }
}
