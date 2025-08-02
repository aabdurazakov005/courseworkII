package org.skypro.course_workII.service;
import org.skypro.course_workII.Question;
import java.util.Collection;

public interface ExaminerService {
    Collection<Question> getQuestions(int amount);
}