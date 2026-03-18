package com.project1.projectmanagementsystem.repo;

import com.project1.projectmanagementsystem.modal.Chat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChatRepo extends JpaRepository<Chat,Long> {
}
