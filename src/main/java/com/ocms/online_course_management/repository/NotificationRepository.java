
package com.ocms.online_course_management.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ocms.online_course_management.entity.Notification;

public interface NotificationRepository
        extends JpaRepository<Notification, Long> {

    List<Notification> findByRecipientEmail(String recipientEmail);

    List<Notification> findByRecipientEmailAndIsReadFalse(
            String recipientEmail);
}
