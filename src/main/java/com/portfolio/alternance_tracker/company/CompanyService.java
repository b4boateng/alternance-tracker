package com.portfolio.alternance_tracker.company;

import com.portfolio.alternance_tracker.company.dto.CompanyRequest;
import com.portfolio.alternance_tracker.company.dto.CompanyResponse;
import com.portfolio.alternance_tracker.exception.ResourceAlreadyExistsException;
import com.portfolio.alternance_tracker.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class CompanyService {
    private final CompanyRepository companyRepository;
    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    private CompanyResponse toCompanyResponse(Company company) {
        return new CompanyResponse(company.getId(), company.getName(), company.getCity(), company.getIndustry(), company.getWebsiteUrl());
    }

    public List<CompanyResponse> getCompanies() {
        List<Company> company = companyRepository.findAll();
        return Collections.singletonList(toCompanyResponse((Company) company));
    }

    public CompanyResponse getCompanyById(Long id) {
        Company company = companyRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + id));
        return toCompanyResponse(company);
    }

    public CompanyResponse createCompany(CompanyRequest companyRequest) {
        Company company = new Company(companyRequest.name(), companyRequest.city(), companyRequest.industry(), companyRequest.websiteUrl());
        if (companyRepository.existsByName((company.getName()))) {
            throw new ResourceAlreadyExistsException("Company with name " + company.getName() + " already exists");
        }

        Company created = companyRepository.save(company);
        return toCompanyResponse(created);
    }

    public CompanyResponse updateCompanyById(Long id, CompanyRequest companyRequest) {
        Company company = companyRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + id));
        company.setName(companyRequest.name());
        company.setCity(companyRequest.city());
        company.setIndustry(companyRequest.industry());
        company.setWebsiteUrl(companyRequest.websiteUrl());
        Company updated = companyRepository.save(company);
        return toCompanyResponse(updated);
    }

    public void deleteCompany(Long id) {
        Company company = companyRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + id));
        companyRepository.delete(company);

    }
}
