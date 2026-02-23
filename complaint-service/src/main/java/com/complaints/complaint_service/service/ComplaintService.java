package com.complaints.complaint_service.service;

import com.complaints.complaint_service.dto.ComplaintDTO;
import com.complaints.complaint_service.entity.Complaint;
import org.springframework.data.domain.Page;

public interface ComplaintService {
    Complaint create(ComplaintDTO dto, String username);
    Page<Complaint> getAll(String category, String status, int page, int size);
}
