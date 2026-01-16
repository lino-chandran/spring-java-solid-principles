package com.lino.api.service;

import com.lino.api.model.Mark;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MarkService {
    public double calculateTotal(List<Mark> marks){
       return marks.isEmpty()? 0.0 : marks.stream()
               .mapToDouble(Mark::getMarks)
               .sum();
    }

    public double calculateAverage(List<Mark> marks){
        return marks.isEmpty()? 0.0 : marks.stream()
                .mapToDouble(Mark::getMarks)
                .average()
                .orElse(0.0);
    }
}
