package com.project1.projectmanagementsystem.controller;


import com.project1.projectmanagementsystem.Requests.CommentRequest;
import com.project1.projectmanagementsystem.Responce.MessageResponce;
import com.project1.projectmanagementsystem.modal.Comment;
import com.project1.projectmanagementsystem.modal.User;
import com.project1.projectmanagementsystem.service.CommentService;
import com.project1.projectmanagementsystem.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;
    @Autowired
    private UserService userService;


    @PostMapping
    public ResponseEntity<Comment> createComment(@RequestBody CommentRequest req,
                                                 @RequestHeader("Authorization")String jwt)throws Exception{
        User user=userService.findUserprofileByJwt(jwt);
        Comment createComment=commentService.createComment(req.getIssueId(),user.getId(),req.getContent());
        return new ResponseEntity<>(createComment, HttpStatus.CREATED);
    }


    @DeleteMapping("/{commentId}")
    public ResponseEntity<MessageResponce>deleteComment(@PathVariable Long commentId,
                                                        @RequestHeader("Authorization")String jwt)throws Exception{
        User user=userService.findUserprofileByJwt(jwt);
        commentService.deleteComment(commentId,user.getId());
        MessageResponce res=new MessageResponce();
        res.setMessage("Comment deleted!");
        return new ResponseEntity<>(res,HttpStatus.OK);
    }

    @GetMapping("/{issueId}")
    public ResponseEntity<List<Comment>> getCommentByIssueId(@PathVariable Long issueId){
        List<Comment> comments=commentService.findCommentByIssueId(issueId);
        return new ResponseEntity<>(comments,HttpStatus.OK);
    }

}
