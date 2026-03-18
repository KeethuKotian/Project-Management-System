package com.project1.projectmanagementsystem.service;


import com.project1.projectmanagementsystem.modal.PlanType;
import com.project1.projectmanagementsystem.modal.Subscription;
import com.project1.projectmanagementsystem.modal.User;
import com.project1.projectmanagementsystem.repo.SubscriptionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class SubscriptionServiceImpl implements SubscriptionService{

    @Autowired
    private UserService userService;
    @Autowired
    private SubscriptionRepo subscriptionRepo;

    @Override
    public Subscription createSubscription(User user) {
        Subscription subscription=new Subscription();
        subscription.setUser(user);
        subscription.setSubStartDate(LocalDate.now());
        subscription.setSubEndDate(LocalDate.now().plusMonths(12));
        subscription.setValid(true);
        subscription.setPlanType(PlanType.FREE);

        return subscriptionRepo.save(subscription);
    }

    @Override
    public Subscription getUserSubscription(Long userId) throws Exception {
        Subscription subscription = subscriptionRepo.findByUserId(userId);
        if (!isValid(subscription)){
            subscription.setPlanType(PlanType.FREE);
            subscription.setSubEndDate(LocalDate.now().plusMonths(12));
            subscription.setSubStartDate(LocalDate.now());
        }
        return subscriptionRepo.save(subscription);
    }

    @Override
    public Subscription upgradeSubscription(Long userId, PlanType planType) {
        Subscription subscription=subscriptionRepo.findByUserId(userId);
        subscription.setPlanType(planType);
        subscription.setSubStartDate(LocalDate.now());

        if (planType.equals(PlanType.ANNUALLY)){
            subscription.setSubEndDate(LocalDate.now().plusMonths(12));
        }else {
            subscription.setSubEndDate(LocalDate.now().plusMonths(1));
        }
        return subscriptionRepo.save(subscription);
    }

    @Override
    public boolean isValid(Subscription subscription) {
        if (subscription.getPlanType().equals(PlanType.FREE)){
            return true;
        }
        LocalDate endDate=subscription.getSubEndDate();
        LocalDate currentDate=LocalDate.now();

        return endDate.isAfter(currentDate)||endDate.equals(currentDate);
    }
}
