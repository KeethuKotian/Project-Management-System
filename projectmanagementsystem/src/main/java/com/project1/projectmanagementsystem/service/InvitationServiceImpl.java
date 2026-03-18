package com.project1.projectmanagementsystem.service;


import com.project1.projectmanagementsystem.modal.Invitation;
import com.project1.projectmanagementsystem.repo.InvitationRepo;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class InvitationServiceImpl implements InvitationService {

    @Autowired
    private InvitationRepo invitationRepo;
    @Autowired
    private EmailService emailService;

    @Override
    public void sendInvitation(String email, Long projectId) throws MessagingException {
        String invitationToken= UUID.randomUUID().toString();

        Invitation invitation=new Invitation();
        invitation.setEmail(email);
        invitation.setProjectId(projectId);
        invitation.setToken(invitationToken);

        invitationRepo.save(invitation);

        String invitationLink="http://localhost:5173/accept_invitation?token="+invitationToken;
        emailService.sendEmailWithToken(email,invitationLink);

    }

    @Override
    public Invitation acceptInvitation(String token, Long userId) throws Exception {
        Invitation invitation=invitationRepo.findByToken(token);
        if(invitation==null){
            throw  new Exception("Invalid invitation Token");
        }

        return invitation;
    }

    @Override
    public String getTokenByUserMail(String userMail) {
        Invitation invitation=invitationRepo.findByEmail(userMail);
        return invitation.getToken();
    }

    @Override
    public void deleteToken(String token) {
        Invitation invitation=invitationRepo.findByToken(token);
        invitationRepo.delete(invitation);

    }
}
