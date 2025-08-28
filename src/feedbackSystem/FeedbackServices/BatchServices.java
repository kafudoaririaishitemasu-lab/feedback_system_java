package feedbackSystem.FeedbackServices;

import feedbackSystem.FeedbackModels.Batch;

import java.util.List;

public interface BatchServices {
    String createBatch(String adminName, String batchName,QuestionServiceImpl userQuestionServiceObj);

    String assignBatch(String adminUserName, String studentName, String studentMobNo, String batch, UserServiceImpl userServiceObj);

    Batch findBatch(String batchName);
    Batch findBatchbyUserName(String userName);

    boolean showBatchStudents(String adminName ,String batchName,UserServiceImpl userServiceObj);

    List<Batch> getBatchList(String batchName);

    Batch checkAdminofBatch(String adminName);

    Batch findBatchbyAdminName(String adminName);

    List<Batch> getAllBatches();

    List<Batch> getAllStudentsOfBatch(String adminName);

    String validateAdminsBatchOrNot(String adminName, String batchName);

}
