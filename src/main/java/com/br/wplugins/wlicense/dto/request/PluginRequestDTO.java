package com.br.wplugins.wlicense.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PluginRequestDTO {

    @NotBlank(message = "Nome do plugin é obrigatório")
    private String name;

    private String description;

    private String version;
}
