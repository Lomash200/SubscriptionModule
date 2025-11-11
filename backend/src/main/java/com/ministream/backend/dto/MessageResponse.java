package com.ministream.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor // Sirf all-args constructor chahiye
public class MessageResponse {
    private String message;
}