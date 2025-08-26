package com.br.wplugins.wlicense.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LicenseRequestDTO {

    @NotNull(message = "ID do usuário é obrigatório")
    private Long userId;

    @NotNull(message = "ID do plugin é obrigatório")
    private Long pluginId;

    @NotNull(message = "Número máximo de servidores é obrigatório")
    private Integer maxServers;

    @NotBlank(message = "Status é obrigatório")
    private String status;
}
