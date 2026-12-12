package com.portfolio.alternance_tracker.interview;

import com.portfolio.alternance_tracker.interview.dto.InterviewStageRequest;
import com.portfolio.alternance_tracker.interview.dto.InterviewStageResponse;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class InterviewStageController {
    private final InterviewStageService interviewStageService;

    public InterviewStageController(InterviewStageService interviewStageService) {
        this.interviewStageService = interviewStageService;
    }


    @PostMapping("api/applications/{id}/stages")
    @ResponseStatus(HttpStatus.OK)
    public InterviewStageResponse createInterviewStage(@Valid @RequestBody InterviewStageRequest interviewStageRequest, @PathVariable Long applicationId) {
        return interviewStageService.createInterviewStage(interviewStageRequest, applicationId);
    }

    @PatchMapping("/api/stages/{id}")
    @ResponseStatus(HttpStatus.OK)
    public InterviewStageResponse updateInterviewStage(@PathVariable long id, @Valid @RequestBody InterviewStageRequest interviewStageRequest) {
        return interviewStageService.updateInterviewStage(id, interviewStageRequest);
    }
}



