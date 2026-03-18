package com.project1.projectmanagementsystem.DTO;

import com.project1.projectmanagementsystem.modal.Project;
import com.project1.projectmanagementsystem.modal.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class IssueDTO {
    private Long id;
    private String title;
    private String discription;
    private String status;
    private Long projectID;
    private String priority;
    private LocalDate duaDate;
    private List<String> tags=new ArrayList<>();
    private Project project;


    private User assignee;

}
