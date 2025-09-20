package com.kk.kidskbc;

import java.util.List;

public class QuizSettings {
    private String subject;
    private int studentClass;
    private String board;
    private int numberOfQuestions;
    private String difficultyLevel;
    List<QuizQuestion> aiquizQuestions;

    // Getters and setters
    public String getSubject() { return subject; }
    @SuppressWarnings("unused")
    public void setSubject(String subject) { this.subject = subject; }

    public int getStudentClass() { return studentClass; }
    @SuppressWarnings("unused")
    public void setStudentClass(int studentClass) { this.studentClass = studentClass; }

    public String getBoard() { return board; }
    @SuppressWarnings("unused")
    public void setBoard(String board) { this.board = board; }

    public int getNumberOfQuestions() { return numberOfQuestions; }
    @SuppressWarnings("unused")
    public void setNumberOfQuestions(int numberOfQuestions) { this.numberOfQuestions = numberOfQuestions; }

    public String getDifficultyLevel() { return difficultyLevel; }
    @SuppressWarnings("unused")
    public void setDifficultyLevel(String difficultyLevel) { this.difficultyLevel = difficultyLevel; }

    @SuppressWarnings("unused")
    public List<QuizQuestion> getAiquizQuestions() { return aiquizQuestions; }

    @SuppressWarnings("unused")
    public void setAiquizQuestions(List<QuizQuestion> aiquizQuestions) { this.aiquizQuestions = aiquizQuestions; }

    @Override
    public String toString() {
        return "QuizSettings{" +
                "Subject='" + subject + '\'' +
                ", Student Class=" + studentClass +
                ", Board='" + board + '\'' +
                ", Number Of Questions=" + numberOfQuestions +
                ", DifficultyLevel='" + difficultyLevel + '\'' +
                '}';
    }
}
