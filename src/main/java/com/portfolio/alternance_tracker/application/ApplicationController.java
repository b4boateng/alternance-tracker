package com.portfolio.alternance_tracker.application;

import com.portfolio.alternance_tracker.application.dto.ApplicationRequest;
import com.portfolio.alternance_tracker.application.dto.ApplicationResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
    private final ApplicationService applicationService;

    public ApplicationController(ApplicationService applicationService) {
        this.applicationService = applicationService;
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<ApplicationResponse> getApplications(@RequestParam(required = false) Status status,
                                                     @RequestParam(required = false) String city,
                                                     @RequestParam(required = false) ContractType contractType,
                                                     Pageable pageable) {

        return applicationService.getApplications(pageable, status, city,  contractType) ;
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ApplicationResponse getApplicationById(@PathVariable Long id){
        return applicationService.getApplicationById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApplicationResponse createApplication(@Valid @RequestBody ApplicationRequest applicationRequest){
        return applicationService.createApplication(applicationRequest);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ApplicationResponse updateApplicationById(@Valid @RequestBody ApplicationRequest applicationRequest, @PathVariable Long id){
        return applicationService.updateApplicationById(id, applicationRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteApplicationById(@PathVariable Long id)
    {
        applicationService.deleteApplicationById(id);
    }


}
