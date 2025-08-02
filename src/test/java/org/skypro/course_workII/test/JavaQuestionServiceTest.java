package org.skypro.course_workII.test;

import org.junit.jupiter.api.Test;
import org.skypro.course_workII.Question;
import org.skypro.course_workII.service.JavaQuestionService;

import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;


class JavaQuestionServiceTest {
    private final JavaQuestionService questionService = new JavaQuestionService();

    @Test
    void testAddQuestion() {
        Question question = questionService.add("Q1", "A1");
        assertNotNull(question);
        assertEquals("Q1", question.getQuestion());
        assertEquals("A1", question.getAnswer());
    }

    @Test
    void testRemoveQuestion() {
        Question question = questionService.add("Q2", "A2");
        Question removed = questionService.remove(question);
        assertEquals(question, removed);
        assertFalse(questionService.getAll().contains(question));
    }

    @Test
    void testGetAllQuestions() {
        questionService.add("Q3", "A3");
        questionService.add("Q4", "A4");
        Collection<Question> allQuestions = questionService.getAll();
        assertEquals(2, allQuestions.size());
    }

    @Test
    void testGetRandomQuestion() {
        questionService.add("Q5", "A5");
        Question randomQuestion = questionService.getRandomQuestion();
        assertNotNull(randomQuestion);
        assertTrue(questionService.getAll().contains(randomQuestion));
    }
}