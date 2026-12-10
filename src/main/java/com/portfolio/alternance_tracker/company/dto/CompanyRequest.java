package com.portfolio.alternance_tracker.company.dto;

import jakarta.validation.constraints.NotBlank;

public record CompanyRequest(
        @NotBlank
        String name,
        @NotBlank
        String city,
        String industry,
        String websiteUrl
) {
}
