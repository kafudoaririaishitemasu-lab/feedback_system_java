package feedbackSystem.FeedbackServices;

public interface QuestionService {
    String createQuestion(String batchName, String questionId, String question);

    String editFeedbackQuestion(String questionId, String newQuestion, String batchName);

    void printAllQuestionOfBatch(String batchName);

    String deleteQuestion(String batchName, String questionId);

    void setDefaultQuestion(String batchName);

    String askQuestionsFromUser(String userName, String batchName, String userMobNo, UserServiceImpl userServiceObj, BatchServicesImpl userBatchServiceObj);

    void showOneStudentAnswerList(String adminName, String studentName, String batchName, String studentMobNo, UserServiceImpl userServiceObj, BatchServicesImpl userBatchServiceObj);

    void answerListBatchWise(String adminName, String batchName, UserServiceImpl userServiceObj, BatchServicesImpl userBatchServiceObj);

}
