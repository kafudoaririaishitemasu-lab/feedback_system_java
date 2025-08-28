package feedbackSystem.FeedbackRepositories;

import feedbackSystem.FeedbackModels.StudentClass;

public interface UserRepository {
    boolean saveUser(StudentClass user);

    StudentClass fetchUserName(String userName);


    StudentClass findUserByUserPhoneNumber(String userPhoneNumber);

}
