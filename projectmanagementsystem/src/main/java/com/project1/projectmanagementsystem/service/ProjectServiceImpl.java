package com.project1.projectmanagementsystem.service;

import com.project1.projectmanagementsystem.modal.Chat;
import com.project1.projectmanagementsystem.modal.Project;
import com.project1.projectmanagementsystem.modal.User;
import com.project1.projectmanagementsystem.repo.ProjectRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProjectServiceImpl implements ProjectService{

   @Autowired
   private ProjectRepo projectRepo;

   @Autowired
   private UserService userService;

   @Autowired
   private ChatService chatService;


    @Override
    public Project createProject(Project project, User user) throws Exception {
        Project createdProject=new Project();

        createdProject.setOwner(user);
        createdProject.setTags(project.getTags());
        createdProject.setName(project.getName());
        createdProject.setCategory(project.getCategory());
        createdProject.setDiscription(project.getDiscription());
        createdProject.getTeam().add(user);
        Project savedProject=projectRepo.save(createdProject);


        Chat chat=new Chat();
        chat.setProject(savedProject);

        Chat projectChat=chatService.createChat(chat);
        savedProject.setChat(projectChat);


        return savedProject;
    }

    @Override
    public List<Project> getProjectByTeam(User user, String category, String tag) throws Exception {
        List<Project> projects=projectRepo.findByTeamContainingOrOwner(user,user);
        if (category!=null){
            projects=projects.stream().filter(project -> project.getCategory().equals(category))
                    .collect(Collectors.toList());
        }
        if (tag!=null){
            projects=projects.stream().filter(project -> project.getTags().contains(tag))
                    .collect(Collectors.toList());
        }
        return projects;
    }

    @Override
    public Project getProjectById(Long projectId) throws Exception {
        Optional<Project>optionalProject=projectRepo.findById(projectId);
        if (optionalProject.isEmpty()){
            throw new Exception("Project not found");
        }
        return optionalProject.get();
    }

    @Override
    public void deleteProject(Long projectId, Long userId) throws Exception {
        getChatByProjectId(projectId);
        projectRepo.deleteById(projectId);

    }

    @Override
    public Project updateProject(Project updateProject, Long id) throws Exception {
        Project project=getProjectById(id);
        project.setName(updateProject.getName());
        project.setDiscription(updateProject.getDiscription());
        project.setTags(updateProject.getTags());
        return projectRepo.save(project);
    }

    @Override
    public void addUserToProject(Long projectId, Long userId) throws Exception {
        Project project=getProjectById(projectId);
        User user=userService.findUserById(userId);

        for(User member:project.getTeam()){
            if(member.getId().equals(userId)){
                return;
            }
        }
        project.getChat().getUsers().add(user);
        project.getTeam().add(user);
        projectRepo.save(project);
    }

    @Override
    public void RemoveUserToProject(Long projectId, Long userId) throws Exception {
        Project project=getProjectById(projectId);
        User user=userService.findUserById(userId);
        if(project.getTeam().contains(user)){
            project.getChat().getUsers().remove(user);
            project.getTeam().remove(user);
        }
        projectRepo.save(project);
    }

    @Override
    public Chat getChatByProjectId(Long projectId) throws Exception {
        Project project=getProjectById(projectId);
        return project.getChat();
    }

    @Override
    public List<Project> searchProject(String keyword, User user) throws Exception {

        return projectRepo.findByNameContainingAndTeamContains(keyword,user);

    }
}
