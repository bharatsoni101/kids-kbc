package com.kk.kidskbc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.bind.annotation.SessionAttributes;

import java.util.*;

@Controller
@SessionAttributes({"quizQuestions", "currentIndex", "selectedAnswers", "quizSettings"})
public class QuizController {
    private static final String CURRENT_INDEX = "currentIndex";

    @GetMapping("/start-quiz")
    public String startQuiz(Model model, @ModelAttribute("quizSettings") QuizSettings settings) {
        // For demo: generate dummy questions based on settings
        model.addAttribute("quizQuestions", settings.getAiquizQuestions());
        model.addAttribute(CURRENT_INDEX, 0);
        model.addAttribute("selectedAnswers", new ArrayList<Integer>());
        return "redirect:/quiz";
    }

    @GetMapping("/quiz")
    public String showQuestion(Model model,
                              @SessionAttribute("quizQuestions") List<QuizQuestion> questions,
                              @SessionAttribute(CURRENT_INDEX) Integer currentIndex,
                              @SessionAttribute("selectedAnswers") List<Integer> selectedAnswers) {
        QuizQuestion currentQuestion = questions.get(currentIndex);
        model.addAttribute("question", currentQuestion);
        model.addAttribute(CURRENT_INDEX, currentIndex);
        model.addAttribute("totalQuestions", questions.size());
        model.addAttribute("selectedAnswer", currentIndex < selectedAnswers.size() ? selectedAnswers.get(currentIndex) : null);
        return "start-quiz";
    }

    @PostMapping("/quiz")
    public String submitAnswer(@RequestParam(value = "answer", required = false) Integer answer,
                               @RequestParam(value = "nav", required = false, defaultValue = "next") String nav,
                               @SessionAttribute("quizQuestions") List<QuizQuestion> questions,
                               @SessionAttribute(CURRENT_INDEX) Integer currentIndex,
                               @SessionAttribute("selectedAnswers") List<Integer> selectedAnswers,
                               Model model) {
        // Save answer if provided
        if (answer != null) {
            if (currentIndex < selectedAnswers.size()) {
                selectedAnswers.set(currentIndex, answer);
            } else {
                selectedAnswers.add(answer);
            }
        }
        // Navigation logic
        if ("prev".equals(nav)) {
            currentIndex = Math.max(0, currentIndex - 1);
        } else {
            // Validate answer for next only
            if (answer == null) {
                model.addAttribute("error", "Please select an answer before proceeding.");
                return showQuestion(model, questions, currentIndex, selectedAnswers);
            }
            currentIndex++;
        }
        model.addAttribute(CURRENT_INDEX, currentIndex);
        if (currentIndex >= questions.size()) {
            return "redirect:/results";
        }
        return "redirect:/quiz";
    }

    @GetMapping("/results")
    public String showResults(Model model,
                              @SessionAttribute("quizQuestions") List<QuizQuestion> questions,
                              @SessionAttribute("selectedAnswers") List<Integer> selectedAnswers,
                              SessionStatus sessionStatus) {
        int correct = 0;
        for (int i = 0; i < questions.size(); i++) {
            if (i < selectedAnswers.size() && selectedAnswers.get(i) == questions.get(i).getCorrectOptionIndex()) {
                correct++;
            }
        }
        model.addAttribute("totalQuestions", questions.size());
        model.addAttribute("correctAnswers", correct);
        model.addAttribute("prize", correct * 1000); // Example prize logic
        sessionStatus.setComplete(); // End session
        return "results";
    }

    @GetMapping("/review-answers")
    public String reviewAnswers(Model model,
                               @SessionAttribute("quizQuestions") List<QuizQuestion> questions,
                               @SessionAttribute("selectedAnswers") List<Integer> selectedAnswers) {
        model.addAttribute("questions", questions);
        model.addAttribute("selectedAnswers", selectedAnswers);
        return "review-answers";
    }
}
