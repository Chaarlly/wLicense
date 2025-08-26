package com.br.wplugins.wlicense.service;

import com.br.wplugins.wlicense.dto.request.PluginRequestDTO;
import com.br.wplugins.wlicense.entity.Plugin;
import jakarta.validation.Valid;

import java.util.List;

public interface PluginService {
    Plugin save(@Valid PluginRequestDTO plugin);
    Plugin update(Long id, @Valid PluginRequestDTO plugin);
    void delete(Long id);
    Plugin findById(Long id);
    List<Plugin> findAll();
}
