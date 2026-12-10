package com.portfolio.alternance_tracker.application.dto;

import com.portfolio.alternance_tracker.application.Status;

import java.util.Map;

public record ApplicationStatsResponse(Long totalApplications, Map<Status, Long> countByStatus, double interviewConversionRate)  {
}
