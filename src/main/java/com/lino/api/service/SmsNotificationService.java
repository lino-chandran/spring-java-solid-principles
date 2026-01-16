package com.lino.api.service;

import com.lino.api.model.Student;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service("smsNotification")
@Slf4j
public class SmsNotificationService implements NotificationService{
    @Override
    public void sendNotification(Student student) {
        log.info("Sending sms notification to {}", student.getFirstName());
    }
}
