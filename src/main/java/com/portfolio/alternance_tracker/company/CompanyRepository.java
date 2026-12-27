package com.portfolio.alternance_tracker.company;

import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CompanyRepository  extends JpaRepository<Company, Long> {
    boolean existsByNameIgnoreCase(String name);



    @Query("""
    SELECT c FROM Company c
    WHERE ( LOWER(c.name) LIKE LOWER(CONCAT('%', :search, '%')))
    OR ( LOWER(c.city) LIKE LOWER(CONCAT('%', :search, '%')))
""")
    Page<Company> search(Pageable pageable,
                         @Param("search") String search);
 }
