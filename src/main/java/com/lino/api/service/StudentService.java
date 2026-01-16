package com.lino.api.service;

import com.lino.api.model.NotificationPreference;
import com.lino.api.model.Student;
import com.lino.api.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final MarkService markService;
    private final NotificationService emailNotification;
    private final NotificationService smsNotification;

    public void saveStudent(Student student){
        double totalMarks = markService.calculateTotal(student.getMarks());
        double averageMarks = markService.calculateAverage(student.getMarks());
        student.setTotalMarks(totalMarks);
        student.setAverageMarks(averageMarks);
        studentRepository.save(student);

        if(NotificationPreference.EMAIL.equals(student.getNotificationPreference()))    {
            emailNotification.sendNotification(student);
        }else {
            smsNotification.sendNotification(student);
        }
    }

    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    public Student getStudentById(Long id){
        return studentRepository.findById(id).orElse(null);
    }
}
