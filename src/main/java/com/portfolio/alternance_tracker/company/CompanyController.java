package com.portfolio.alternance_tracker.company;

import com.portfolio.alternance_tracker.company.dto.CompanyRequest;
import com.portfolio.alternance_tracker.company.dto.CompanyResponse;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/company")
public class CompanyController {
 private final CompanyService companyService;
 public CompanyController(CompanyService companyService) {
     this.companyService = companyService;
 }
    @GetMapping("/api/company")
    public List<CompanyResponse> getCompanies() {
        return companyService.getCompanies();
    }

    @GetMapping("/api/company/{id}")
    public CompanyResponse getCompany(@PathVariable Long id) {
     return companyService.getCompanyById(id);
    }

    @PostMapping("/api/company")
    public CompanyResponse createCompany(@RequestBody CompanyRequest companyRequest) {
     return companyService.createCompany(companyRequest);
    }

    @PutMapping("api/company/{id}")
    public CompanyResponse updateCompanyById(@RequestBody CompanyRequest companyRequest, @PathVariable Long id) {
     return companyService.updateCompanyById(id, companyRequest);
    }

    @DeleteMapping("/api/company/{id}")
    public void deleteCompany(@PathVariable Long id) {
      companyService.deleteCompany(id);
    }
}
