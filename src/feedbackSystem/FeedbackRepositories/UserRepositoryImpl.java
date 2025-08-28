package feedbackSystem.FeedbackRepositories;

import feedbackSystem.FeedbackModels.StudentClass;

import java.util.ArrayList;
import java.util.List;

public class UserRepositoryImpl implements UserRepository{

    private List<StudentClass> userssData = new ArrayList<>();


    @Override
    public StudentClass fetchUserName(String userName) {
        for(StudentClass i : userssData){
            if(i.getUserName().equals(userName)){
                return i;
            }
        }
        return null;
    }

    public boolean saveUser(StudentClass user) {
        return userssData.add(user);
    }

    @Override
    public StudentClass findUserByUserPhoneNumber(String userPhoneNumber) {
        for(StudentClass i : userssData){
            if(i.getUsertMobNo().equals(userPhoneNumber)){
                return i;
            }
        }
       return null;
    }
}
