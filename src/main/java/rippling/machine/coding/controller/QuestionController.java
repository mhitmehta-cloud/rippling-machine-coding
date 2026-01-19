package rippling.machine.coding.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import rippling.machine.coding.model.AddQuestionRequest;
import rippling.machine.coding.model.Question;
import rippling.machine.coding.service.QuestionService;
import rippling.machine.coding.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    private final QuestionService questionService;
    private final UserService userService;

    @Autowired
    public QuestionController(
            final QuestionService questionService,
            final UserService userService) {
        this.questionService = questionService;
        this.userService = userService;
    }

    @PostMapping()
    public ResponseEntity<String> createQuestion(
            @RequestBody @Valid final AddQuestionRequest request
    ) {
        userService.validateUser(request.getCreator());
        String id = questionService.createQuestion(
                request.getTitle(),
                request.getDescription(),
                request.getCreator()
        );
        System.out.println("Created a new question with id - " + id);
        return ResponseEntity.ok(id);
    }

    @GetMapping
    public ResponseEntity<List<Question>> getQuestions() {
        List<Question> questions = questionService.getQuestions();
        System.out.println("Got " + questions.size() + " questions");
        return ResponseEntity.ok(questions);
    }
}
