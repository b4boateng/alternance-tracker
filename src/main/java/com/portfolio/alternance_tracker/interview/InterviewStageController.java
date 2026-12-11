package com.portfolio.alternance_tracker.interview;

import com.portfolio.alternance_tracker.interview.dto.InterviewStageRequest;
import com.portfolio.alternance_tracker.interview.dto.InterviewStageResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interview")
public class InterviewStageController {
    private final InterviewStageService interviewStageService;
    public InterviewStageController(InterviewStageService interviewStageService) {
        this.interviewStageService = interviewStageService;
    }
    @GetMapping("/api/applications/{id}/stages")
    public List<InterviewStageResponse> getInterview() {
        return interviewStageService.getInterviewStages();
    }

    @GetMapping("/api/intervie/{id}")
    public InterviewStageResponse getInterviewStage(@PathVariable long id) {
        return interviewStageService.getInterviewStageById(id);
    }

    @PostMapping("api/interview")
    public InterviewStageResponse createInterviewStage(@Valid @RequestBody InterviewStageRequest interviewStageRequest, Long applicationId) {
        return interviewStageService.createInterviewStage(interviewStageRequest, applicationId);
    }

    @PatchMapping("/api/stages/{id}")
    public InterviewStageResponse updateInterviewStage(@PathVariable long id, @Valid @RequestBody InterviewStageRequest interviewStageRequest) {
        return interviewStageService.updateInterviewStage(id, interviewStageRequest);
    }

    @DeleteMapping("/api/interview/{id}")
    public void deleteInterviewStage(@PathVariable long id) {
        interviewStageService.deleteInterviewStage(id);
    }
}
