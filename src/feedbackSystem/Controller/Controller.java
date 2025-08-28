package feedbackSystem.Controller;

import feedbackSystem.FeedbackModels.Batch;
import feedbackSystem.FeedbackModels.StudentClass;
import feedbackSystem.FeedbackServices.BatchServicesImpl;
import feedbackSystem.FeedbackServices.QuestionServiceImpl;
import feedbackSystem.FeedbackServices.UserServiceImpl;

import java.util.List;

public class Controller {
    UserServiceImpl userServiceObj = new UserServiceImpl();
    BatchServicesImpl userBatchServiceObj = new BatchServicesImpl();
    QuestionServiceImpl userQuestionServiceObj = new QuestionServiceImpl();
    public boolean signup(String userName, String userMobNo,String userPassword, String userRole) {
        return userServiceObj.signup(userName,userMobNo,userPassword, userRole);
    }
    public StudentClass signIn(String userPhoneNumber, String userPassword) {
        return userServiceObj.signIn(userPhoneNumber,userPassword);
    }

    public String createBatch(String adminName, String batchName ) {
        return userBatchServiceObj.createBatch(adminName,batchName,userQuestionServiceObj);
    }

    public String assignBatch(String adminUserName , String studentName, String studentMobNo, String batch) {
        return userBatchServiceObj.assignBatch(adminUserName,studentName,studentMobNo,batch,userServiceObj);
    }

    public boolean showBatchStudents(String adminName ,String batchName) {
        return userBatchServiceObj.showBatchStudents(adminName,batchName,userServiceObj);
    }

    public String createFeedbackQuestion(String batchName, String questionId, String Question) {
      return userQuestionServiceObj.createQuestion(batchName, questionId, Question);
    }

    public String editFeedbackQuestion(String questionId, String newEditedQuestion, String batchName) {
        return userQuestionServiceObj.editFeedbackQuestion(questionId, newEditedQuestion, batchName);
    }

    public void printFeedbackQuestion(String batchName) {
        userQuestionServiceObj.printAllQuestionOfBatch(batchName);
    }

    public void deleteFeedbackQuestion(String batchName,String questionId) {
        userQuestionServiceObj.deleteQuestion(batchName, questionId);
    }

    public void askQuestions(String userName, String batchName,String userMobNo) {
        userQuestionServiceObj.askQuestionsFromUser(userName,batchName,userMobNo,userServiceObj,userBatchServiceObj);
    }

    public void oneStudentAnswersList(String adminName, String studentName, String batchName, String studentMobNo) {
        userQuestionServiceObj.showOneStudentAnswerList(adminName,studentName,batchName,studentMobNo,userServiceObj,userBatchServiceObj);
    }

    public void answerListBatchWise(String adminName, String batchName) {
        userQuestionServiceObj.answerListBatchWise(adminName,batchName,userServiceObj,userBatchServiceObj);
    }


    public List<Batch> showAllBatches() {
        return userBatchServiceObj.getAllBatches();
    }

    public List<Batch> getAllStudentsOfBatch(String adminName) {
        return userBatchServiceObj.getAllStudentsOfBatch(adminName);
    }

    public String validateAdminsBatchOrNot(String adminName, String batchName) {
        return userBatchServiceObj.validateAdminsBatchOrNot(adminName,batchName);
    }


}
