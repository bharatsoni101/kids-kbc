package com.kk.kidskbc;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import jakarta.validation.Valid;

import java.util.List;

@Controller
@SessionAttributes("quizSettings")
public class QuizSettingsController {

    private final ChatClient chatClient;

    public QuizSettingsController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/quiz-settings"; // Thymeleaf template name (lowercase)
    }

    @GetMapping("/quiz-settings")
    public String showQuizSettingsForm(Model model) {
        model.addAttribute("quizSettings", new QuizSettings());
        return "quiz-setting";
    }

    @PostMapping("/quiz-settings")
    public String submitQuizSettings(@Valid @ModelAttribute("quizSettings") QuizSettings quizSettings,
                                     BindingResult bindingResult,
                                     Model model) {
        // Basic validation
        if (quizSettings.getSubject() == null || quizSettings.getSubject().isEmpty()) {
            bindingResult.rejectValue("subject", "error.subject", "Subject is required");
        }
        if (quizSettings.getStudentClass() < 1 || quizSettings.getStudentClass() > 12) {
            bindingResult.rejectValue("studentClass", "error.studentClass", "Class must be between 1 and 12");
        }
        if (quizSettings.getBoard() == null || quizSettings.getBoard().isEmpty()) {
            bindingResult.rejectValue("board", "error.board", "Board is required");
        }
        if (quizSettings.getNumberOfQuestions() < 3 || quizSettings.getNumberOfQuestions() > 10) {
            bindingResult.rejectValue("numberOfQuestions", "error.numberOfQuestions", "Number of questions must be between 3 and 10");
        }
        if (quizSettings.getDifficultyLevel() == null || quizSettings.getDifficultyLevel().isEmpty()) {
            bindingResult.rejectValue("difficultyLevel", "error.difficultyLevel", "Difficulty level is required");
        }
        if (bindingResult.hasErrors()) {
            return "quiz-setting";
        }
        String prompt = "Share questions with details "+ quizSettings.toString();
        System.out.println("prompt : "+prompt);
        ResponseEntity<ChatCompletionResponse> airesponse  = chatClient.promptWithText(prompt);
        System.out.println("airesponse ===>  : "+airesponse);
        //Code to Convert AI response to List<QuizQuestion> and store in session can be added here
        List<QuizQuestion>  aiquizQuestions = QuizQuestionParser.parseQuestions(airesponse.getBody().getChoices().getFirst().getMessage().getContent());
        quizSettings.setAiquizQuestions(aiquizQuestions);

        model.addAttribute("quizSettings", quizSettings);

        return "redirect:/start-quiz";
    }
}
