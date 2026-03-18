package com.project1.projectmanagementsystem.controller;


import com.project1.projectmanagementsystem.DTO.IssueDTO;
import com.project1.projectmanagementsystem.Requests.IssueRequest;
import com.project1.projectmanagementsystem.Responce.AuthResponse;
import com.project1.projectmanagementsystem.Responce.MessageResponce;
import com.project1.projectmanagementsystem.modal.Issue;
import com.project1.projectmanagementsystem.modal.User;
import com.project1.projectmanagementsystem.service.IssueService;
import com.project1.projectmanagementsystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/issue")
public class IssueController {

    @Autowired
    private IssueService issueService;
    @Autowired
    private UserService userService;

    @GetMapping("/{issueId}")
    public ResponseEntity<Issue>getIssueById(@PathVariable Long issueId)throws Exception{
        return ResponseEntity.ok(issueService.getIsuueById(issueId));
    }

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<Issue>>getIssueByProjectId(@PathVariable Long projectId)throws Exception{
        return ResponseEntity.ok(issueService.getIssueByProjectId(projectId));
    }

    @PostMapping
    public ResponseEntity<IssueDTO>createIssue(@RequestBody IssueRequest issueRequest,
                                               @RequestHeader("Authorization")String token)throws Exception{

        User tokenUser=userService.findUserprofileByJwt(token);
        User user=userService.findUserById(tokenUser.getId());


        Issue createdIssue=issueService.createIssue(issueRequest,tokenUser);
        IssueDTO issueDTO=new IssueDTO();
        issueDTO.setDiscription(createdIssue.getDiscription());
        issueDTO.setDuaDate(createdIssue.getDuaDate());
        issueDTO.setId(createdIssue.getId());
        issueDTO.setPriority(createdIssue.getPriority());
        issueDTO.setProject(createdIssue.getProject());
        issueDTO.setProjectID(createdIssue.getProjectID());
        issueDTO.setStatus(createdIssue.getStatus());
        issueDTO.setTitle(createdIssue.getTitle());
        issueDTO.setTags(createdIssue.getTags());
        issueDTO.setAssignee(createdIssue.getAssignee());

        return ResponseEntity.ok(issueDTO);

    }


    @DeleteMapping("/{issueId}")
    public ResponseEntity<MessageResponce>deleteIssue(@PathVariable Long issueId,
                                                      @RequestHeader("Authorization")String token)throws Exception{
        User user=userService.findUserprofileByJwt(token);
        issueService.deleteIssue(issueId,user.getId());

        MessageResponce res=new MessageResponce();
        res.setMessage("Issue deleted");

        return ResponseEntity.ok(res);
    }


    @PutMapping("/{issueId}/assignee/{userId}")
    public  ResponseEntity<Issue> addUserToIssue(@PathVariable Long issueId,
                                                 @PathVariable Long userId)throws Exception{
        Issue issue=issueService.addUserToIssue(issueId,userId);
        return ResponseEntity.ok(issue);
    }


    @PutMapping("/{issueId}/status/{status}")
    public ResponseEntity<Issue>updateIssueStatus(@PathVariable String status,
                                                  @PathVariable Long issueId)throws Exception{
        Issue issue=issueService.updateStatus(issueId,status);
        return ResponseEntity.ok(issue);
    }






}
