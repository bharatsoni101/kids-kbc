package com.kk.kidskbc;

import java.util.*;
import java.util.regex.*;

public class QuizQuestionParser {
    public static List<QuizQuestion> parseQuestions(String input) {
        List<QuizQuestion> questions = new ArrayList<>();
        // Extract settings
        String subject = extractSetting(input, "Subject:");
        int studentClass = Integer.parseInt(extractSetting(input, "Student Class:"));
        String board = extractSetting(input, "Board:");
        String difficulty = extractSetting(input, "Difficulty Level:");

        // Find all question blocks

        Pattern qPattern = Pattern.compile("\\*\\*Question (\\d+):\\*\\*(.*?)\\*\\*Answer:\\*\\* (.*?)\\n", Pattern.DOTALL);
        Matcher qMatcher = qPattern.matcher(input);
        while (qMatcher.find()) {
            String qBlock = qMatcher.group(2).trim();
            String answerRaw = qMatcher.group(3).trim();

            // Extract question text (up to first option)
            int optStart = qBlock.indexOf("A)");
            String questionText = qBlock.substring(0, optStart).trim();

            // Extract options
            List<String> options = new ArrayList<>();
            Pattern optPattern = Pattern.compile("([A-D])\\) (.*?)(?=\\n|$)");
            Matcher optMatcher = optPattern.matcher(qBlock);
            while (optMatcher.find()) {
                options.add(optMatcher.group(2).trim());
            }

            // Find correct option index
            Pattern ansPattern = Pattern.compile("([A-D])\\)");
            Matcher ansMatcher = ansPattern.matcher(answerRaw);
            int correctIndex = 0;
            if (ansMatcher.find()) {
                correctIndex = ansMatcher.group(1).charAt(0) - 'A';
            }

            QuizQuestion qq = new QuizQuestion(
                questionText,
                options,
                correctIndex,
                subject,
                studentClass,
                board,
                difficulty
            );
            questions.add(qq);
        }
        return questions;
    }

    private static String extractSetting(String input, String key) {
        Pattern p = Pattern.compile(key + "\\s*(.*)");
        Matcher m = p.matcher(input);
        if (m.find()) {
            return m.group(1).trim();
        }
        return "";
    }
}

