package com.gl.notificationService.service;


import org.springframework.stereotype.Service;

import com.gl.notificationService.model.Notification;
import com.gl.notificationService.repository.NotificationRepository;

import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository repo;

    public NotificationService(NotificationRepository repo) {
        this.repo = repo;
    }

    public Notification createNotification(Notification n) {
        return repo.save(n);
    }

    public List<Notification> getUserNotifications(Long userId) {
        return repo.findByUserId(userId);
    }

    public void markAsRead(Long id) {
        Notification n = repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        n.setRead(true);
        repo.save(n);
    }

    public void deleteNotification(Long id) {
        repo.deleteById(id);
    }
}

