package com.quizapp.service;

import com.quizapp.dao.QuizDAO;
import com.quizapp.dao.ResultDAO;
import com.quizapp.model.Question;
import com.quizapp.model.User;

import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class QuizService {
    private QuizDAO quizDAO = new QuizDAO();
    private ResultDAO resultDAO = new ResultDAO();

    public void startQuiz(User user) {
        List<Question> questions = quizDAO.getAllQuestions();
        if (questions.isEmpty()) {
            System.out.println("No questions available. Ask admin to add questions.");
            return;
        }

        Collections.shuffle(questions);

        Scanner sc = new Scanner(System.in);
        int score = 0;
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println();
            System.out.println("Q" + (i + 1) + ": " + q.getQuestionText());
            System.out.println("1) " + q.getOption1());
            System.out.println("2) " + q.getOption2());
            System.out.println("3) " + q.getOption3());
            System.out.println("4) " + q.getOption4());
            System.out.print("Your answer (1-4): ");

            int ans = -1;
            try {
                ans = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                ans = -1;
            }

            if (ans == q.getCorrectOption()) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! Correct option: " + q.getCorrectOption());
            }
        }

        System.out.println();
        System.out.println("Quiz finished. Score: " + score + "/" + questions.size());
        resultDAO.saveResult(user.getId(), score, questions.size());
    }
}
