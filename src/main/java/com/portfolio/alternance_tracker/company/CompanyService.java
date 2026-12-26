package com.portfolio.alternance_tracker.company;

import com.portfolio.alternance_tracker.company.dto.CompanyRequest;
import com.portfolio.alternance_tracker.company.dto.CompanyResponse;
import com.portfolio.alternance_tracker.exception.ResourceAlreadyExistsException;
import com.portfolio.alternance_tracker.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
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

    @Transactional(readOnly = true)
    public Page<CompanyResponse> getCompanies(String city, Pageable pageable) {
        Page<Company> companiesPage = (city != null && !city.isBlank())
                ? companyRepository.findByCityIgnoreCase(city, (java.awt.print.Pageable) pageable)
                : companyRepository.findAll(pageable);

        return companiesPage.map(this::toCompanyResponse);
    }

    @Transactional(readOnly = true)
    public CompanyResponse getCompanyById(Long id) {
        Company company = companyRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + id));
        return toCompanyResponse(company);
    }

    @Transactional
    public CompanyResponse createCompany(CompanyRequest companyRequest) {
        Company company = new Company(companyRequest.name(), companyRequest.city(), companyRequest.industry(), companyRequest.websiteUrl());
        if (companyRepository.existsByNameIgnoreCase((companyRequest.name()))) {
            throw new ResourceAlreadyExistsException("Company with name " + companyRequest.name() + " already exists");
        }

        Company created = companyRepository.save(company);
        return toCompanyResponse(created);
    }

    @Transactional
    public CompanyResponse updateCompanyById(Long id, CompanyRequest companyRequest) {
        Company company = companyRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + id));
        company.setName(companyRequest.name());
        company.setCity(companyRequest.city());
        company.setIndustry(companyRequest.industry());
        company.setWebsiteUrl(companyRequest.websiteUrl());
        Company updated = companyRepository.save(company);
        return toCompanyResponse(updated);
    }

    @Transactional
    public void deleteCompany(Long id) {
        Company company = companyRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Company not found with id: " + id));
        companyRepository.delete(company);

    }
}
