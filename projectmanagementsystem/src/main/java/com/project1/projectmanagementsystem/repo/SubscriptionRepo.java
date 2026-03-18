package com.project1.projectmanagementsystem.repo;

import com.project1.projectmanagementsystem.modal.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubscriptionRepo extends JpaRepository<Subscription,Long> {

    Subscription findByUserId(Long userId);
}
