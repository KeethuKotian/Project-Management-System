package com.project1.projectmanagementsystem.service;


import com.project1.projectmanagementsystem.Requests.IssueRequest;
import com.project1.projectmanagementsystem.modal.Issue;
import com.project1.projectmanagementsystem.modal.Project;
import com.project1.projectmanagementsystem.modal.User;
import com.project1.projectmanagementsystem.repo.IssueRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IssueServiceImpl implements IssueService{

    @Autowired
    private IssueRepo issueRepo;

    @Autowired
    private ProjectService projectService;
    @Autowired
    private UserService userService;

    @Override
    public Issue getIsuueById(Long issueId) throws Exception {
        Optional<Issue>issue=issueRepo.findById(issueId);
        if(issue.isPresent()){
            return issue.get();
        }
        throw new Exception("No issuees found with issueId: "+issueId);
    }

    @Override
    public List<Issue> getIssueByProjectId(Long projectId) throws Exception {
        return issueRepo.findByProjectID(projectId);
    }

    @Override
    public Issue createIssue(IssueRequest issueRequest, User user) throws Exception {
        Project project=projectService.getProjectById(issueRequest.getProjectId());
        Issue issue=new Issue();
        issue.setTitle(issueRequest.getTitle());
        issue.setDiscription(issueRequest.getDiscription());
        issue.setStatus(issueRequest.getStatus());
        issue.setProjectID(issueRequest.getProjectId());
        issue.setPriority(issueRequest.getPriority());
        issue.setDuaDate(issueRequest.getDuaDate());

        issue.setProject(project);

        return  issueRepo.save(issue);

    }

    @Override
    public void deleteIssue(Long issueId, Long userId) throws Exception {

        issueRepo.deleteById(issueId);
    }

    @Override
    public Issue addUserToIssue(Long issueId, Long userId) throws Exception {
        User user=userService.findUserById(userId);
        Issue issue=getIsuueById(issueId);
        issue.setAssignee(user);

        return issueRepo.save(issue);
    }

    @Override
    public Issue updateStatus(Long issueId, String status) throws Exception {
        Issue issue=getIsuueById(issueId);
        issue.setStatus(status);
        return issueRepo.save(issue);
    }
}
