package com.project1.projectmanagementsystem.service;

import com.project1.projectmanagementsystem.modal.Chat;
import com.project1.projectmanagementsystem.repo.ChatRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImpl implements ChatService{

    @Autowired
    private ChatRepo chatRepo;


    @Override
    public Chat createChat(Chat chat) {
        return chatRepo.save(chat);
    }
}
