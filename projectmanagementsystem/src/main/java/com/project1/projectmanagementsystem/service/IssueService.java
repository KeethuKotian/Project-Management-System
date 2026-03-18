package com.project1.projectmanagementsystem.service;

import com.project1.projectmanagementsystem.Requests.IssueRequest;
import com.project1.projectmanagementsystem.modal.Issue;
import com.project1.projectmanagementsystem.modal.User;

import java.util.List;
import java.util.Optional;

public interface IssueService {

    Issue getIsuueById(Long issueId)throws Exception;

    List<Issue> getIssueByProjectId(Long projectId)throws Exception;

    Issue createIssue(IssueRequest issue, User user)throws Exception;



    void deleteIssue(Long issueId,Long userId)throws Exception;

    Issue addUserToIssue(Long issueId,Long userId)throws Exception;

    Issue updateStatus(Long issueId,String status)throws Exception;




}
