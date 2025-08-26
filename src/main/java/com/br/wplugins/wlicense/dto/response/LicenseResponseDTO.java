package com.br.wplugins.wlicense.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LicenseResponseDTO {
    private Long id;
    private String licenseKey; // desencriptado
    private Integer maxServers;
    private String status;
    private Long userId;
    private Long pluginId;
}
