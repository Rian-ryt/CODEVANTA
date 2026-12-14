
package com.codevanta.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    record QuizQuestion(
        String id,
        String level,
        String question,
        List<String> options,
        String correctAnswer,
        String explanation
    ) {}

    record QuestionResponse(
        String id,
        String level,
        String question,
        List<String> options
    ) {}

    record AnswerRequest(
        String questionId,
        String selectedOption
    ) {}

    record AnswerResult(
        boolean correct,
        String correctAnswer,
        String explanation,
        int points,
        String message
    ) {}

    private final List<QuizQuestion> questions = List.of(

        new QuizQuestion(
            "B1", "BEGINNER",
            "Which keyword is used to create a class in Java?",
            List.of("function", "class", "define", "struct"),
            "class",
            "The class keyword is used to declare a class in Java."
        ),

        new QuizQuestion(
            "B2", "BEGINNER",
            "Which method is the entry point of a Java program?",
            List.of("start()", "run()", "main()", "init()"),
            "main()",
            "The main() method is the entry point of a standard Java application."
        ),

        new QuizQuestion(
            "B3", "BEGINNER",
            "Which data type stores true or false?",
            List.of("int", "String", "boolean", "double"),
            "boolean",
            "The boolean data type stores true or false values."
        ),

        new QuizQuestion(
            "I1", "INTERMEDIATE",
            "Which concept allows a class to inherit another class?",
            List.of("Encapsulation", "Inheritance", "Abstraction", "Polymorphism"),
            "Inheritance",
            "Inheritance allows one class to acquire properties and methods of another."
        ),

        new QuizQuestion(
            "I2", "INTERMEDIATE",
            "Which collection does not allow duplicate elements?",
            List.of("ArrayList", "LinkedList", "HashSet", "Vector"),
            "HashSet",
            "HashSet stores unique elements and does not allow duplicates."
        ),

        new QuizQuestion(
            "I3", "INTERMEDIATE",
            "Which keyword is used to handle exceptions?",
            List.of("try", "final", "static", "new"),
            "try",
            "The try block contains code that may cause an exception."
        ),

        new QuizQuestion(
            "A1", "ADVANCED",
            "Which Java feature supports multiple threads?",
            List.of("Multithreading", "Serialization", "Compilation", "Casting"),
            "Multithreading",
            "Multithreading allows multiple threads to execute concurrently."
        ),

        new QuizQuestion(
            "A2", "ADVANCED",
            "Which interface is commonly used to define a task for a thread?",
            List.of("Runnable", "Serializable", "Comparable", "Cloneable"),
            "Runnable",
            "Runnable defines a task that can be executed by a thread."
        ),

        new QuizQuestion(
            "A3", "ADVANCED",
            "Which keyword prevents a method from being overridden?",
            List.of("static", "final", "private", "abstract"),
            "final",
            "A final method cannot be overridden by a subclass."
        )
    );

    @GetMapping("/health")
    public java.util.Map<String, String> health() {
        return java.util.Map.of(
            "application", "CODEVANTA",
            "module", "Quiz Arena",
            "status", "Backend Connected Successfully!"
        );
    }

    @GetMapping("/questions")
    public List<QuestionResponse> getQuestions(
        @RequestParam(defaultValue = "BEGINNER") String level
    ) {
        return questions.stream()
            .filter(q -> q.level().equalsIgnoreCase(level))
            .map(q -> new QuestionResponse(
                q.id(),
                q.level(),
                q.question(),
                q.options()
            ))
            .toList();
    }

    @PostMapping("/answer")
    public AnswerResult checkAnswer(@RequestBody AnswerRequest request) {

        QuizQuestion question = questions.stream()
            .filter(q -> q.id().equalsIgnoreCase(request.questionId()))
            .findFirst()
            .orElse(null);

        if (question == null) {
            return new AnswerResult(
                false, "", "Question not found.", 0,
                "Invalid question"
            );
        }

        boolean correct = question.correctAnswer()
            .equalsIgnoreCase(request.selectedOption());

        return new AnswerResult(
            correct,
            question.correctAnswer(),
            question.explanation(),
            correct ? 10 : 0,
            correct ? "Correct answer! +10 XP" : "Incorrect answer!"
        );
    }
}
