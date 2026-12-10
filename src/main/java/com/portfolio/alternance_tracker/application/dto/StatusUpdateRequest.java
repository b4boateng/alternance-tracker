package com.portfolio.alternance_tracker.application.dto;

import com.portfolio.alternance_tracker.application.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record StatusUpdateRequest(@NotNull Status status) {
}
