package com.complaints.complaint_service.service;

import com.complaints.complaint_service.dto.ComplaintDTO;
import com.complaints.complaint_service.entity.Complaint;
import com.complaints.complaint_service.feignclient.NotificationClient;
import com.complaints.complaint_service.repository.ComplaintRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class ComplaintServiceImpl implements ComplaintService {

    @Autowired
    private ComplaintRepository repository;

    @Autowired
    private NotificationClient notificationClient;

    @Override
    public Complaint create(ComplaintDTO dto, String username) {

        Complaint complaint = new Complaint();
        complaint.setTitle(dto.getTitle());
        complaint.setDescription(dto.getDescription());
        complaint.setCategory(dto.getCategory());
        complaint.setLocation(dto.getLocation());
        complaint.setStatus("OPEN");
        complaint.setViews(0);
        complaint.setUsername(username);

        Complaint saved = repository.save(complaint);

        NotificationDTO notify = new NotificationDTO();
        notify.setMessage("New complaint created: " + saved.getTitle());

        notificationClient.sendNotification(notify);

        return saved;
    }

    @Override
    public Page<Complaint> getAll(String category, String status, int page, int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        return repository.findByCategoryContainingAndStatusContaining(
                category == null ? "" : category,
                status == null ? "" : status,
                pageable);
    }
}
