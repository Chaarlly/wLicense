package com.br.wplugins.wlicense.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LicenseValidationRequest {
    private String licenseKey;
    private String ip;
    private Integer port;
}
