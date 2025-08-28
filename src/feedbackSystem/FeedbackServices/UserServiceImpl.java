package feedbackSystem.FeedbackServices;

import feedbackSystem.FeedbackModels.StudentClass;
import feedbackSystem.FeedbackRepositories.UserRepositoryImpl;

public class UserServiceImpl implements UserService{
    UserRepositoryImpl userRepositoryObj = new UserRepositoryImpl();

    @Override
    public boolean signup(String userName, String userMobNo, String userPassword, String userRole) {
        StudentClass newUser = new StudentClass(userName,userMobNo,userPassword,userRole);
        boolean returnValue = userRepositoryObj.saveUser(newUser);
        System.out.println(returnValue);
        return returnValue;
    }

    @Override
    public StudentClass signIn(String userPhoneNumber, String userPassword) {
        StudentClass returnUserValue = userRepositoryObj.findUserByUserPhoneNumber(userPhoneNumber);
        if(returnUserValue != null){
            if(returnUserValue.getUserpassword().equals(userPassword)){
                return returnUserValue;
            }
            else {
                return null;
            }
        }
        return null;
    }

    public StudentClass fetchUserName(String userName){
        return userRepositoryObj.fetchUserName(userName);
    }

    @Override
    public StudentClass fetchbyUserMobNo(String studentMobno) {
        return userRepositoryObj.findUserByUserPhoneNumber(studentMobno);
    }
}
