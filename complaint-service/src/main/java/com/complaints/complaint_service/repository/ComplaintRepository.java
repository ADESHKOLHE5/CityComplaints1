package com.complaints.complaint_service.repository;

import com.complaints.complaint_service.entity.Complaint;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;


public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    Page<Complaint> findByCategoryContainingAndStatusContaining(
            String category, String status, Pageable pageable);
}