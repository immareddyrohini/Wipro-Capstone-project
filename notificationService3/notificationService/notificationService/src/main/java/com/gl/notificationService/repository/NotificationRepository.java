package com.gl.notificationService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gl.notificationService.model.Notification;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByUserId(Long userId);
}
