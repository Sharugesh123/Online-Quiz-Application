package com.quizapp.model;

import java.sql.Timestamp;

public class Result {
    private int id;
    private int userId;
    private int score;
    private int totalQuestions;
    private Timestamp takenAt;

    public Result() {}

    public Result(int id, int userId, int score, int totalQuestions, Timestamp takenAt) {
        this.id = id; this.userId = userId; this.score = score; this.totalQuestions = totalQuestions; this.takenAt = takenAt;
    }

    public int getId() { return id; }
    public int getUserId() { return userId; }
    public int getScore() { return score; }
    public int getTotalQuestions() { return totalQuestions; }
    public Timestamp getTakenAt() { return takenAt; }
}
