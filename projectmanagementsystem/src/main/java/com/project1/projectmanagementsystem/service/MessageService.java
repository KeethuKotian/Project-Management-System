package com.project1.projectmanagementsystem.service;

import com.project1.projectmanagementsystem.modal.Message;

import java.util.List;

public interface MessageService {

    Message sendMessage(Long senderId,Long projectId,String content)throws Exception;

    List<Message> getMeesageByProjectId(Long projectId)throws Exception;
}
