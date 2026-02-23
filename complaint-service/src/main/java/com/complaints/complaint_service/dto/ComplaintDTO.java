package com.complaints.complaint_service.dto;

import lombok.Data;

@Data
public class ComplaintDTO {
    private String title;
    private String description;
    private String category;
    private String location;
}