package com.kk.kidskbc;

import java.util.List;

public class QuizQuestion {
    private final String questionText;
    private final List<String> options;
    private final int correctOptionIndex;
    private final String subject;
    private final int studentClass;
    private final String board;
    private final String difficultyLevel;

    public QuizQuestion(String questionText, List<String> options, int correctOptionIndex,
                        String subject, int studentClass, String board, String difficultyLevel) {
        this.questionText = questionText;
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
        this.subject = subject;
        this.studentClass = studentClass;
        this.board = board;
        this.difficultyLevel = difficultyLevel;
    }

    public String getQuestionText() { return questionText; }
    public List<String> getOptions() { return options; }
    public int getCorrectOptionIndex() { return correctOptionIndex; }
    public String getSubject() { return subject; }
    public int getStudentClass() { return studentClass; }
    public String getBoard() { return board; }
    public String getDifficultyLevel() { return difficultyLevel; }
}
