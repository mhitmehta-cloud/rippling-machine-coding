package rippling.machine.coding.dao;

import org.springframework.stereotype.Component;
import rippling.machine.coding.model.Question;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Component
public class QuestionStore {
    Map<String, Question> questions;

    public QuestionStore() {
        this.questions = new HashMap<>();
    }

    public void save(Question question) {
        questions.put(question.getId(), question);
    }

    public Collection<Question> getAll() {
        return questions.values();
    }
}
