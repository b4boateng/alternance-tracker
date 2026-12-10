package com.portfolio.alternance_tracker.interview.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

public record InterviewStageResponse(Long id, String stageName, String interviewerName, LocalDateTime scheduledAt, Boolean passed, String feedback) {
    public InterviewStageResponse(Long id, String stageName, LocalDateTime scheduledAt, String interviewerName, String feedback, Boolean passed) {
        this(id, stageName, interviewerName, scheduledAt, passed, feedback);

    }
}
