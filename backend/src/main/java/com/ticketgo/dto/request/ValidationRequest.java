package com.ticketgo.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ValidationRequest {
    @NotBlank(message = "QR code is required")
    private String qrCode;
    
    private String location;
    private String deviceInfo;
}

