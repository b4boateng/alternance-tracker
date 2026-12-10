package com.portfolio.alternance_tracker.application.dto;

import com.portfolio.alternance_tracker.application.ContractType;
import com.portfolio.alternance_tracker.application.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record ApplicationRequest(@NotNull Long companyId, @NotBlank String jobTitle, @NotNull ContractType contractType, @NotNull Status status, LocalDate appliedDate, String jobPostingUrl, String notes) {
}
