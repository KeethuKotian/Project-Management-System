package com.project1.projectmanagementsystem.controller;


import com.project1.projectmanagementsystem.Requests.InviteRequest;
import com.project1.projectmanagementsystem.Responce.MessageResponce;
import com.project1.projectmanagementsystem.modal.Chat;
import com.project1.projectmanagementsystem.modal.Invitation;
import com.project1.projectmanagementsystem.modal.Project;
import com.project1.projectmanagementsystem.modal.User;
import com.project1.projectmanagementsystem.service.InvitationService;
import com.project1.projectmanagementsystem.service.ProjectService;
import com.project1.projectmanagementsystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/project")
public class ProjectController {

    @Autowired
    private ProjectService projectService;
    @Autowired
    private UserService userService;
    @Autowired
    private InvitationService invitationService;


    @GetMapping
    public ResponseEntity<List<Project>>getProjects(@RequestParam(required = false)String category,
                                                    @RequestParam(required = false)String tag,
                                                    @RequestHeader("Authorization")String jwt) throws Exception {
        User user=userService.findUserprofileByJwt(jwt);
        List<Project> projects=projectService.getProjectByTeam(user,category,tag);
        return new ResponseEntity<>(projects, HttpStatus.OK);

    }

    @GetMapping("/{projectId}")
    public ResponseEntity<Project> getProjectsByID(@PathVariable Long projectId,
                                                   @RequestHeader("Authorization")String jwt) throws Exception {
        User user=userService.findUserprofileByJwt(jwt);
        Project project=projectService.getProjectById(projectId);
        return new ResponseEntity<>(project, HttpStatus.OK);

    }

    @PostMapping
    public ResponseEntity<Project> createProject(@RequestHeader("Authorization")String jwt,
                                                 @RequestBody Project project
    ) throws Exception {
        User user=userService.findUserprofileByJwt(jwt);
        Project createdProject =projectService.createProject(project,user);
        return new ResponseEntity<>(createdProject, HttpStatus.OK);

    }

    @PatchMapping("/{projectId}")
    public ResponseEntity<Project>updateProject(@PathVariable Long projectId,
                                                @RequestHeader("Authorization")String jwt,
                                                @RequestBody Project project
    ) throws Exception {
        User user=userService.findUserprofileByJwt(jwt);
        Project updatedProject =projectService.updateProject(project,projectId);
        return new ResponseEntity<>(updatedProject, HttpStatus.OK);

    }

    @DeleteMapping("/{projectId}")
    public ResponseEntity<MessageResponce> deleteProject(@PathVariable Long projectId,
                                                         @RequestHeader("Authorization")String jwt

    ) throws Exception {
        User user=userService.findUserprofileByJwt(jwt);
        projectService.deleteProject(projectId,user.getId());
        MessageResponce res=new MessageResponce("Project deleted successfully");
        return new ResponseEntity<>(res, HttpStatus.OK);

    }

    @GetMapping("/search")
    public ResponseEntity<List<Project>>searchProject(@RequestParam(required = false)String keyword,
                                                      @RequestHeader("Authorization")String jwt) throws Exception {
        User user=userService.findUserprofileByJwt(jwt);
        List<Project> projects=projectService.searchProject(keyword,user);
        return new ResponseEntity<>(projects, HttpStatus.OK);

    }

    @GetMapping("/{projectId}/chat")
    public ResponseEntity<Chat>getChatByProjectsID(@PathVariable Long projectId,
                                                  @RequestHeader("Authorization")String jwt) throws Exception {
        User user=userService.findUserprofileByJwt(jwt);
        Chat chat=projectService.getChatByProjectId(projectId);
        return new ResponseEntity<>(chat, HttpStatus.OK);

    }

    @PostMapping("/invite")
    public ResponseEntity<MessageResponce> inviteProject(@RequestBody InviteRequest inviteRequest,
                                                 @RequestHeader("Authorization")String jwt

    ) throws Exception {
        User user=userService.findUserprofileByJwt(jwt);
        invitationService.sendInvitation(inviteRequest.getEmail(),inviteRequest.getProjectId());
        MessageResponce res=new MessageResponce("Invitation sent!");
        return new ResponseEntity<>(res, HttpStatus.OK);

    }

    @GetMapping("/accept_invitation")
    public ResponseEntity<Invitation> acceptInvitation(@RequestParam String token,
                                                         @RequestHeader("Authorization")String jwt

    ) throws Exception {
        User user=userService.findUserprofileByJwt(jwt);
        Invitation invitation = invitationService.acceptInvitation(token, user.getId());
        projectService.addUserToProject(invitation.getProjectId(),user.getId());

        return new ResponseEntity<>(invitation, HttpStatus.ACCEPTED);

    }




}
