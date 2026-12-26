package com.portfolio.alternance_tracker.application;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;

public interface ApplicationRepository extends JpaRepository<Application,Long> {
    Page<Application> findByName(Long userId, Pageable pageable);

    Page<Application> findByUserIdAndStatus(Long userId, Status status, Pageable pageable);

    Page<Application> findByUserId(Long userId, Pageable pageable);
}
