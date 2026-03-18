package com.project1.projectmanagementsystem.Requests;

import lombok.Data;

import java.time.LocalDate;

@Data
public class IssueRequest {

    private  String title;
    private  String discription;
    private  String status;

    private Long projectId;
    private String priority;
    private LocalDate duaDate;
}
