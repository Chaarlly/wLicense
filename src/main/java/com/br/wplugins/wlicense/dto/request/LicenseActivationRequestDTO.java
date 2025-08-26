package com.br.wplugins.wlicense.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LicenseActivationRequestDTO {

    private String licenseKey;

    @NotBlank(message = "IP é obrigatório")
    private String ip;

    @NotNull(message = "Porta é obrigatória")
    private Integer port;
}
