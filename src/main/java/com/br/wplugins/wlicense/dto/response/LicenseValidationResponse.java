package com.br.wplugins.wlicense.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LicenseValidationResponse {
    private boolean valid;
    private String message;
    private int remainingActivations;
}
