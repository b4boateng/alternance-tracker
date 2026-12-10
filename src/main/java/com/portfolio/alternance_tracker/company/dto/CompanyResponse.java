package com.portfolio.alternance_tracker.company.dto;

import com.portfolio.alternance_tracker.company.Company;

public record CompanyResponse (Long id, String name, String city, String industry, String websiteUrl) {
}
