package com.portfolio.alternance_tracker.company;

import com.portfolio.alternance_tracker.company.dto.CompanyRequest;
import com.portfolio.alternance_tracker.company.dto.CompanyResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/companies")
public class CompanyController {
 private final CompanyService companyService;
 public CompanyController(CompanyService companyService) {
     this.companyService = companyService;
 }
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<CompanyResponse> getCompanies(@RequestParam(required = false)String search, Pageable pageable) {
        return companyService.getCompanies(search, pageable);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CompanyResponse getCompany(@PathVariable Long id) {
     return companyService.getCompanyById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CompanyResponse createCompany(@Valid @RequestBody CompanyRequest companyRequest) {
     return companyService.createCompany(companyRequest);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CompanyResponse updateCompanyById(@Valid @RequestBody CompanyRequest companyRequest, @PathVariable Long id) {
     return companyService.updateCompanyById(id, companyRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCompany(@PathVariable Long id) {
      companyService.deleteCompany(id);
    }
}
