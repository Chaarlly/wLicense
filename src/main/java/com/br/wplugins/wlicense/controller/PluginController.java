package com.br.wplugins.wlicense.controller;

import com.br.wplugins.wlicense.dto.request.PluginRequestDTO;
import com.br.wplugins.wlicense.entity.Plugin;
import com.br.wplugins.wlicense.service.PluginService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/plugins")
@RequiredArgsConstructor
public class PluginController {

    private final PluginService pluginService;

    @PostMapping
    public ResponseEntity<Plugin> createPlugin(@Valid @RequestBody PluginRequestDTO dto) {
        return ResponseEntity.ok(pluginService.save(dto));
    }

    @GetMapping
    public ResponseEntity<List<Plugin>> getAllPlugins() {
        return ResponseEntity.ok(pluginService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Plugin> getPlugin(@PathVariable Long id) {
        return ResponseEntity.ok(pluginService.findById(id));
    }
}