package com.portfolio.alternance_tracker.application;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;

public interface ApplicationRepository extends JpaRepository<Application,Long> {
    Page<Application> findByUserIdAndStatus(Long userId, Status status, Pageable pageable);

    Page<Application> findByUserId(Long userId, Pageable pageable);

    @Query("""
        SELECT a FROM Application a
        WHERE a.user.id = :userId
          AND (:status IS NULL OR a.status = :status)
          AND (:city IS NULL OR LOWER(a.company.city) = LOWER(CAST( :city AS STRING)))
          AND (:contractType IS NULL OR a.contractType =:contractType)
        """)
    Page<Application> search(@Param("userId") Long userId,
                             @Param("status") Status status,
                             @Param("city")  String city,
                             @Param("contractType")   ContractType contractType,
                             Pageable pageable);
}