package com.lino.api.service;

import com.lino.api.model.NotificationPreference;
import com.lino.api.model.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationManager {

    private final NotificationService emailNotification;
    private final NotificationService smsNotification;

    public void sendNotification(Student student) {
        if(NotificationPreference.EMAIL.equals(student.getNotificationPreference()))    {
            emailNotification.sendNotification(student);
        }else {
            smsNotification.sendNotification(student);
        }
    }
}
