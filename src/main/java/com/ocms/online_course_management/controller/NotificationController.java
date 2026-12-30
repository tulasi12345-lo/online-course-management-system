
package com.ocms.online_course_management.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.ocms.online_course_management.entity.Notification;
import com.ocms.online_course_management.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(
            NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping
    public Notification createNotification(
            @RequestBody Notification notification) {
        return notificationService.createNotification(notification);
    }

    @GetMapping
    public List<Notification> getAllNotifications() {
        return notificationService.getAllNotifications();
    }

    @GetMapping("/recipient/{email}")
    public List<Notification> getNotificationsByRecipient(
            @PathVariable String email) {
        return notificationService.getNotificationsByRecipient(email);
    }

    @GetMapping("/unread/{email}")
    public List<Notification> getUnreadNotifications(
            @PathVariable String email) {
        return notificationService.getUnreadNotifications(email);
    }

    @PutMapping("/{id}/read")
    public Notification markAsRead(@PathVariable Long id) {
        return notificationService.markAsRead(id);
    }

    @DeleteMapping("/{id}")
    public String deleteNotification(@PathVariable Long id) {
        notificationService.deleteNotification(id);
        return "Notification deleted successfully";
    }
}
