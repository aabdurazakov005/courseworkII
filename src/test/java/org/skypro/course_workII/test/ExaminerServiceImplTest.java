package org.skypro.course_workII.test;

import org.junit.jupiter.api.Test;
import org.skypro.course_workII.Question;
import org.skypro.course_workII.service.ExaminerServiceImpl;
import org.skypro.course_workII.service.JavaQuestionService;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collection;
import java.util.HashSet;

import static org.junit.jupiter.api.Assertions.*;

class ExaminerServiceImplTest {

    private final JavaQuestionService questionService = new JavaQuestionService();
    private final ExaminerServiceImpl examinerService = new ExaminerServiceImpl(questionService);

    @Test
    void testGetQuestions() {
        questionService.add("Q1", "A1");
        questionService.add("Q2", "A2");
        questionService.add("Q3", "A3");

        Collection<Question> questions = examinerService.getQuestions(2);
        assertEquals(2, questions.size());
    }

    @Test
    void testGetQuestionsThrowsWhenNotEnough() {
        questionService.add("Q1", "A1");
        assertThrows(ResponseStatusException.class, () -> examinerService.getQuestions(2));
    }

    @Test
    void testGetQuestionsReturnsUniqueQuestions() {
        questionService.add("Q1", "A1");
        questionService.add("Q2", "A2");
        questionService.add("Q3", "A3");

        Collection<Question> questions = examinerService.getQuestions(3);
        assertEquals(3, new HashSet<>(questions).size());
    }
}