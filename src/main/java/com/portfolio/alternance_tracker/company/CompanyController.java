package com.portfolio.alternance_tracker.company;

import com.portfolio.alternance_tracker.company.dto.CompanyRequest;
import com.portfolio.alternance_tracker.company.dto.CompanyResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/companies")
public class CompanyController {
 private final CompanyService companyService;
 public CompanyController(CompanyService companyService) {
     this.companyService = companyService;
 }
    @GetMapping("/api/companies")
    public List<CompanyResponse> getCompanies() {
        return companyService.getCompanies();
    }

    @GetMapping("/api/companies/{id}")
    public CompanyResponse getCompany(@PathVariable Long id) {
     return companyService.getCompanyById(id);
    }

    @PostMapping("/api/companies")
    public CompanyResponse createCompany(@Valid @RequestBody CompanyRequest companyRequest) {
     return companyService.createCompany(companyRequest);
    }

    @PutMapping("api/companies/{id}")
    public CompanyResponse updateCompanyById(@Valid @RequestBody CompanyRequest companyRequest, @PathVariable Long id) {
     return companyService.updateCompanyById(id, companyRequest);
    }

    @DeleteMapping("/api/companies/{id}")
    public void deleteCompany(@PathVariable Long id) {
      companyService.deleteCompany(id);
    }
}
