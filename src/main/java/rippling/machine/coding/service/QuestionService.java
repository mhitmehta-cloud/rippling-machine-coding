package rippling.machine.coding.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rippling.machine.coding.dao.QuestionStore;
import rippling.machine.coding.model.Question;

import java.util.List;
import java.util.UUID;

@Service
public class QuestionService {

    private final QuestionStore questionStore;

    @Autowired
    public QuestionService(QuestionStore questionStore) {
        this.questionStore = questionStore;
    }

    public String createQuestion(String title, String description, String creator) {
        String id = UUID.randomUUID().toString();
        Question question = new Question(
                title,
                id,
                creator,
                description
        );
        questionStore.save(question);
        return id;
    }

    public List<Question> getQuestions() {
        return questionStore.getAll().stream().toList();
    }
}
