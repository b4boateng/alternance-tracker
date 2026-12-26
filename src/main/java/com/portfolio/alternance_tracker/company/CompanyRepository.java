package com.portfolio.alternance_tracker.company;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Pageable;

public interface CompanyRepository  extends JpaRepository<Company, Long> {
    boolean existsByNameIgnoreCase(String name);

    Page<Company> findByCityIgnoreCase(String city, Pageable pageable);
}
