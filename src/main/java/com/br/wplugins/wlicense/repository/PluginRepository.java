package com.br.wplugins.wlicense.repository;

import com.br.wplugins.wlicense.entity.Plugin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PluginRepository extends JpaRepository<Plugin,Long> {
}
