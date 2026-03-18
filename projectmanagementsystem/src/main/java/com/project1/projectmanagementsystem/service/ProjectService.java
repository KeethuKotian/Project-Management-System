package com.project1.projectmanagementsystem.service;

import com.project1.projectmanagementsystem.modal.Chat;
import com.project1.projectmanagementsystem.modal.Project;
import com.project1.projectmanagementsystem.modal.User;


import java.util.List;

public interface ProjectService {

    Project createProject(Project project,User user)throws Exception;

    List<Project> getProjectByTeam(User user,String category,String tag)throws Exception;

    Project getProjectById(Long projectId)throws Exception;

    void deleteProject(Long projectId,Long userId)throws Exception;

    Project updateProject(Project updateProject,Long id)throws Exception;

    void addUserToProject(Long projectId,Long userId)throws Exception;

    void RemoveUserToProject(Long projectId,Long userId)throws Exception;

    Chat getChatByProjectId(Long projectId)throws Exception;

    List<Project> searchProject(String keyword,User user)throws Exception;


}
