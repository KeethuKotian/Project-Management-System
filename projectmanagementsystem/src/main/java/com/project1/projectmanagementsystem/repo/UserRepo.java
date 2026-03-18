package com.project1.projectmanagementsystem.repo;


import com.project1.projectmanagementsystem.modal.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepo extends JpaRepository<User,Long> {
     User findByEmail(String email);


}
