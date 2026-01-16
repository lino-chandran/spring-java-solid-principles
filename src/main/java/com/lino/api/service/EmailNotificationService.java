package com.lino.api.service;

import com.lino.api.model.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service("emailNotification")
@Slf4j
public class EmailNotificationService implements NotificationService{
    @Override
    public void sendNotification(Student student) {
        log.info("Sending email notification to {}", student.getFirstName());
    }
}
