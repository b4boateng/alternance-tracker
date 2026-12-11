package com.portfolio.alternance_tracker.company;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository  extends JpaRepository<Company, Long> {
    boolean existsByNameIgnoreCase(String name);
}
