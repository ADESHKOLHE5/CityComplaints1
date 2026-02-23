package com.complaints.complaint_service.controller;

import com.complaints.complaint_service.dto.ComplaintDTO;
import com.complaints.complaint_service.entity.Complaint;
import com.complaints.complaint_service.service.ComplaintService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/complaints")
public class ComplaintController {

    @Autowired
    private ComplaintService service;

    @PostMapping
    public ResponseEntity<Complaint> create(
            @RequestBody ComplaintDTO dto,
            HttpServletRequest request){

        String username = (String) request.getAttribute("username");
        return ResponseEntity.ok(service.create(dto, username));
    }

    @GetMapping
    public Page<Complaint> getAll(
            @RequestParam(required=false) String category,
            @RequestParam(required=false) String status,
            @RequestParam(defaultValue="0") int page,
            @RequestParam(defaultValue="5") int size){

        return service.getAll(category, status, page, size);
    }
}