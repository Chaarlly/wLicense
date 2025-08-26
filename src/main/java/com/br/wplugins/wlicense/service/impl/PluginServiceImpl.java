package com.br.wplugins.wlicense.service.impl;

import com.br.wplugins.wlicense.dto.request.PluginRequestDTO;
import com.br.wplugins.wlicense.entity.Plugin;
import com.br.wplugins.wlicense.repository.PluginRepository;
import com.br.wplugins.wlicense.service.PluginService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PluginServiceImpl implements PluginService {

    private final PluginRepository pluginRepository;

    @Override
    public Plugin save(@Valid PluginRequestDTO dto) {
        Plugin plugin = Plugin.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .version(dto.getVersion())
                .build();
        return pluginRepository.save(plugin);
    }

    @Override
    public Plugin update(Long id, @Valid PluginRequestDTO dto) {
        Plugin existing = pluginRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plugin não encontrado"));

        existing.setName(dto.getName());
        existing.setDescription(dto.getDescription());
        existing.setVersion(dto.getVersion());

        return pluginRepository.save(existing);
    }

    @Override
    public void delete(Long id) {
        pluginRepository.deleteById(id);
    }

    @Override
    public Plugin findById(Long id) {
        return pluginRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plugin não encontrado"));
    }

    @Override
    public List<Plugin> findAll() {
        return pluginRepository.findAll();
    }
}
