package com.project1.projectmanagementsystem.service;

import com.project1.projectmanagementsystem.modal.PlanType;
import com.project1.projectmanagementsystem.modal.Subscription;
import com.project1.projectmanagementsystem.modal.User;

public interface SubscriptionService {

    Subscription createSubscription(User user);

    Subscription getUserSubscription(Long userId)throws Exception;

    Subscription upgradeSubscription(Long userId, PlanType planType);

    boolean isValid(Subscription subscription);

}
