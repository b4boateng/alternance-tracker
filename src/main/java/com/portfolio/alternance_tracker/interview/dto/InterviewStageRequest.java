package com.portfolio.alternance_tracker.interview.dto;

import com.portfolio.alternance_tracker.application.Application;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record InterviewStageRequest (@NotBlank String stageName, @NotNull LocalDateTime scheduledAt, @Size(max = 100, message= "Interviewer name must not exceed 100 characters") String interviewerName, String feedback, Boolean passed) {

}
