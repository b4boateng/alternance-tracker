package com.portfolio.alternance_tracker.application;

import com.portfolio.alternance_tracker.application.dto.ApplicationRequest;
import com.portfolio.alternance_tracker.application.dto.ApplicationResponse;
import com.portfolio.alternance_tracker.company.Company;
import com.portfolio.alternance_tracker.company.CompanyRepository;
import com.portfolio.alternance_tracker.exception.ResourceNotFoundException;
import com.portfolio.alternance_tracker.exception.UnauthorizedException;
import com.portfolio.alternance_tracker.interview.dto.InterviewStageResponse;
import com.portfolio.alternance_tracker.user.User;
import com.portfolio.alternance_tracker.user.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;

    public ApplicationService(ApplicationRepository applicationRepository, CompanyRepository companyRepository, UserRepository userRepository) {
        this.applicationRepository = applicationRepository;
        this.companyRepository = companyRepository;
        this.userRepository =  userRepository;
    }

    private User getCurrentUser() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        //change null to exception after adding exceptions
        return userRepository.findByUsername(username).orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    private ApplicationResponse toApplicationResponse(Application application) {
        List<InterviewStageResponse> stageResponses = application.getInterview() == null
                ? List.of()
                : application.getInterview().stream()
                .map(stage -> new InterviewStageResponse(
                        stage.getId(),
                        stage.getStageName(),
                        stage.getScheduledAt(),
                        stage.getInterviewerName(),
                        stage.getFeedback(),
                        stage.getPassed()
                ))
                .toList();

        return new ApplicationResponse(
                application.getId(),
                application.getCompany().getName(),
                application.getCompany().getCity(),
                application.getJobTitle(),
                application.getContractType(),
                application.getStatus(),
                application.getAppliedDate(),
                application.getJobPostingUrl(),
                application.getNotes(),
                stageResponses
        );}

    @Transactional(readOnly = true)
    public Page<ApplicationResponse> getApplications( Pageable pageable, Status status, String city, ContractType contractType) {
        User currentUser = getCurrentUser();
       return applicationRepository.search(currentUser.getId(), status, city, contractType, pageable ).map(application -> toApplicationResponse(application));


    }

    @Transactional(readOnly = true)
    public ApplicationResponse getApplicationById(Long id){
        //add exceptions later
        Application app = findOwnedApplication(id);
        return toApplicationResponse(app);
    }

    @Transactional
    public ApplicationResponse createApplication(ApplicationRequest applicationRequest){
        User currentUser = getCurrentUser();
        Optional<Company> companyOpt = companyRepository.findById(applicationRequest.companyId());
        Company company = companyOpt.orElseThrow(() -> new ResourceNotFoundException("Company not found"));
        Status status = (applicationRequest.status() != null) ? applicationRequest.status() : Status.WISHLIST;
        Application app = new Application(company, currentUser, List.of(), applicationRequest.notes(), applicationRequest.jobPostingUrl(), applicationRequest.appliedDate(),  status, applicationRequest.contractType(), applicationRequest.jobTitle() );
        Application application = applicationRepository.save(app);
        return toApplicationResponse(application);
    }

    @Transactional
    public ApplicationResponse updateApplicationById(Long id, ApplicationRequest applicationRequest){
        Application application = findOwnedApplication(id);
        Company company = companyRepository.findById(applicationRequest.companyId()).orElseThrow(() -> new ResourceNotFoundException("Company not found"));

        application.setCompany(company);
        application.setStatus(applicationRequest.status());
        application.setJobTitle(applicationRequest.jobTitle());
        application.setContractType(applicationRequest.contractType());
        application.setAppliedDate(applicationRequest.appliedDate());
        application.setJobPostingUrl(applicationRequest.jobPostingUrl());
        application.setNotes(applicationRequest.notes());

        Application applicationUpdated = applicationRepository.save(application);

        return toApplicationResponse(applicationUpdated);
    }

    @Transactional
    public void deleteApplicationById(Long id){
        Application application = findOwnedApplication(id);
        applicationRepository.delete(application);

    }


    private Application findOwnedApplication(Long id){
        Application application = applicationRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Application not found with id:" +id));

        User currentUser = getCurrentUser();
        if (!application.getUser().getId().equals(currentUser.getId())){
            throw new UnauthorizedException("You are not allowed to perform this action");
        }
        return application;
    }
}
