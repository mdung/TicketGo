package com.ticketgo.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ValidationResponse {
    private String status;
    private String message;
    private Long ticketId;
    private String eventName;
    private Boolean isValid;
}

