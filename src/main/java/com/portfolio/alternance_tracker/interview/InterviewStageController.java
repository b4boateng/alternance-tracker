package com.portfolio.alternance_tracker.interview;

import com.portfolio.alternance_tracker.interview.dto.InterviewStageRequest;
import com.portfolio.alternance_tracker.interview.dto.InterviewStageResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interview")
public class InterviewStageController {
    private final InterviewStageService interviewStageService;
    public InterviewStageController(InterviewStageService interviewStageService) {
        this.interviewStageService = interviewStageService;
    }
    @GetMapping("/api/interview")
    public List<InterviewStageResponse> getInterview() {
        return interviewStageService.getInterviewStages();
    }

    @GetMapping("/api/intervie/{id}")
    public InterviewStageResponse getInterviewStage(@PathVariable long id) {
        return interviewStageService.getInterviewStageById(id);
    }

    @PostMapping("api/interview")
    public InterviewStageResponse createInterviewStage(@RequestBody InterviewStageRequest interviewStageRequest) {
        return interviewStageService.createInterviewStage(interviewStageRequest);
    }

    @PutMapping("/api/interview/{id}")
    public InterviewStageResponse updateInterviewStage(@PathVariable long id, @RequestBody InterviewStageRequest interviewStageRequest) {
        return interviewStageService.updateInterviewStage(id, interviewStageRequest);
    }

    @DeleteMapping("/api/interview/{id}")
    public void deleteInterviewStage(@PathVariable long id) {
        interviewStageService.deleteInterviewStage(id);
    }
}
