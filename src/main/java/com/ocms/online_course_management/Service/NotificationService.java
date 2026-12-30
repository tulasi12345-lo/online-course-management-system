
package com.ocms.online_course_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ocms.online_course_management.entity.Notification;
import com.ocms.online_course_management.repository.NotificationRepository;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(
            NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public Notification createNotification(Notification notification) {
        return notificationRepository.save(notification);
    }

    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    public List<Notification> getNotificationsByRecipient(
            String recipientEmail) {
        return notificationRepository.findByRecipientEmail(recipientEmail);
    }

    public List<Notification> getUnreadNotifications(
            String recipientEmail) {
        return notificationRepository
                .findByRecipientEmailAndIsReadFalse(recipientEmail);
    }

    public Notification markAsRead(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Notification not found"));

        notification.setRead(true);

        return notificationRepository.save(notification);
    }

    public void deleteNotification(Long id) {
        notificationRepository.deleteById(id);
    }
}
