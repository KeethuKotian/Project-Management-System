package com.project1.projectmanagementsystem.controller;


import com.project1.projectmanagementsystem.Requests.MessageRequest;
import com.project1.projectmanagementsystem.modal.Chat;
import com.project1.projectmanagementsystem.modal.Message;
import com.project1.projectmanagementsystem.modal.User;
import com.project1.projectmanagementsystem.service.MessageService;
import com.project1.projectmanagementsystem.service.ProjectService;
import com.project1.projectmanagementsystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    @Autowired
    private MessageService messageService;
    @Autowired
    private UserService userService;
    @Autowired
    private ProjectService projectService;

    @PostMapping("/send")
    public ResponseEntity<Message> sendMessage(@RequestBody MessageRequest request)throws Exception{
        User user=userService.findUserById(request.getSenderId());

        Chat chats=projectService.getProjectById(request.getProjectId()).getChat();

        if (chats==null)throw new Exception("Chat not found!");

        Message sentMessage=messageService.sendMessage(request.getSenderId(),request.getProjectId(),request.getContent());
        return ResponseEntity.ok(sentMessage);
    }

    @GetMapping("/chat/{projectId}")
    public ResponseEntity<List<Message>> getMessageByChatId(@PathVariable Long projectId)throws Exception{
        List<Message> messages=messageService.getMeesageByProjectId(projectId);
        return ResponseEntity.ok(messages);
    }

}
