package com.portfolio.alternance_tracker.interview;

import com.portfolio.alternance_tracker.application.ApplicationRepository;
import com.portfolio.alternance_tracker.company.CompanyRepository;
import com.portfolio.alternance_tracker.interview.dto.InterviewStageRequest;
import com.portfolio.alternance_tracker.interview.dto.InterviewStageResponse;
import com.portfolio.alternance_tracker.user.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class InterviewStageService {
    private final ApplicationRepository applicationRepository;
    private final InterviewStageRepository interviewStageRepository;

    public InterviewStageService(InterviewStageRepository interviewStageRepository, ApplicationRepository applicationRepository) {
        this.interviewStageRepository = interviewStageRepository;
        this.applicationRepository = applicationRepository;
    }

    private InterviewStageResponse toInterviewStageResponse(InterviewStage interviewStage) {
        return new InterviewStageResponse(interviewStage.getId(),interviewStage.getStageName(), interviewStage.getInterviewerName() ,interviewStage.getScheduledAt(),interviewStage.getPassed(), interviewStage.getFeedback());
    }

    public List<InterviewStageResponse> getInterviewStages() {
       List<InterviewStage> interviewStage = interviewStageRepository.findAll();
       return Collections.singletonList(toInterviewStageResponse((InterviewStage) interviewStage));

    }

    public InterviewStageResponse getInterviewStageById(long id) {
        InterviewStage interviewStage = interviewStageRepository.findById(id).orElse(null);
        return toInterviewStageResponse(interviewStage);
    }

    public InterviewStageResponse createInterviewStage(InterviewStageRequest interviewStage) {
        InterviewStage interviewStageEntity = new InterviewStage(interviewStage.passed(), interviewStage.feedback(), interviewStage.scheduledAt().atStartOfDay(), interviewStage.stageName());
        InterviewStage created =  interviewStageRepository.save(interviewStageEntity);
        return toInterviewStageResponse(created);
    }

    public InterviewStageResponse updateInterviewStage(long id, InterviewStageRequest interviewStageRequest) {
        InterviewStage interviewStage = interviewStageRepository.findById(id).orElse(null);
        interviewStage.setStageName(interviewStageRequest.stageName());
        interviewStage.setScheduledAt(interviewStageRequest.scheduledAt().atStartOfDay());
        interviewStage.setFeedback(interviewStageRequest.feedback());
        interviewStage.setPassed(interviewStageRequest.passed());

        InterviewStage updated = interviewStageRepository.save(interviewStage);
        return toInterviewStageResponse(updated);
    }

    public void deleteInterviewStage(long id) {
        InterviewStage interviewStage = interviewStageRepository.findById(id).orElse(null);
        interviewStageRepository.deleteById(id);
    }
}
