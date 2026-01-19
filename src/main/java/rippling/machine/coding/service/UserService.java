package rippling.machine.coding.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import rippling.machine.coding.dao.QuestionStore;
import rippling.machine.coding.dao.UserStore;
import rippling.machine.coding.exception.QuestionServiceException;
import rippling.machine.coding.model.Question;

import java.util.List;
import java.util.UUID;

import static rippling.machine.coding.constants.ErrorMessages.INVALID_USER;

@Service
public class UserService {

    private final UserStore userStore;

    @Autowired
    public UserService(UserStore userStore) {
        this.userStore = userStore;
    }

    public void validateUser(final String id) {
        if(!userStore.userExists(id)) {
            throw new QuestionServiceException(INVALID_USER);
        }
    }
}
