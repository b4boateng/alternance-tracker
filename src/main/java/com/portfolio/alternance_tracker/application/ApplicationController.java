package com.portfolio.alternance_tracker.application;

import com.portfolio.alternance_tracker.application.dto.ApplicationRequest;
import com.portfolio.alternance_tracker.application.dto.ApplicationResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/app")
public class ApplicationController {
    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping("/api/applications")
    public List<ApplicationResponse> getApplications() {

        return applicationService.getApplications() ;
    }

    @GetMapping("api/applications/{id}")
    public ApplicationResponse getApplicationById(@PathVariable Long id){
        return applicationService.getApplicationById(id);
    }

    @PostMapping("api/application")
    public ApplicationResponse createApplication(@RequestBody ApplicationRequest applicationRequest){
        return applicationService.createApplication(applicationRequest);
    }

    @PutMapping("api/application/{id}")
    public ApplicationResponse updateApplicationById(@RequestBody ApplicationRequest applicationRequest, @PathVariable Long id){
        return applicationService.updateApplicationById(id, applicationRequest);
    }

    @DeleteMapping("api/application/{id}")
    public void deleteApplicationById(@PathVariable Long id){
        applicationService.deleteApplicationById(id);
    }
}
