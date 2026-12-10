package com.portfolio.alternance_tracker.application.dto;

import com.portfolio.alternance_tracker.application.ContractType;
import com.portfolio.alternance_tracker.application.Status;
import com.portfolio.alternance_tracker.interview.dto.InterviewStageResponse;

import java.time.LocalDate;
import java.util.List;

public record ApplicationResponse (Long id, String companyName, String city, String jobTitle, ContractType contractType, Status status, LocalDate appliedDate, String jobPostingUrl, String notes, List<InterviewStageResponse> stages) {



}

