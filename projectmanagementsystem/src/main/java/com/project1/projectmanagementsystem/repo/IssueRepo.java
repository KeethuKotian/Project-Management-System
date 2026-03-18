package com.project1.projectmanagementsystem.repo;

import com.project1.projectmanagementsystem.modal.Issue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IssueRepo extends JpaRepository<Issue,Long> {

    public List<Issue>findByProjectID(Long id);

}
