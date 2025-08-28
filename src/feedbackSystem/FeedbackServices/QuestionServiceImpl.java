package feedbackSystem.FeedbackServices;

import feedbackSystem.FeedbackModels.Batch;
import feedbackSystem.FeedbackModels.Question;
import feedbackSystem.FeedbackModels.StudentClass;
import feedbackSystem.FeedbackRepositories.QuestionRepositoryImpl;

import java.util.List;
import java.util.Scanner;

public class QuestionServiceImpl implements QuestionService {
    QuestionRepositoryImpl userQuestionRepositoryObj = new QuestionRepositoryImpl();
    Scanner sc = new Scanner(System.in);

    @Override
    public void setDefaultQuestion(String batchName) {
        Question defaultQuestion1 = new Question(batchName, "Do you have any doubt of today's class", "1","active");
        userQuestionRepositoryObj.addNewQuestion(defaultQuestion1);
        Question defaultQuestion2 = new Question(batchName, "How much you rate for today Class", "2","active");
        userQuestionRepositoryObj.addNewQuestion(defaultQuestion2);
        Question defaultQuestion3 = new Question(batchName, "can you understand everything which our faculty trying" +
                " to understand you", "3","active");
        userQuestionRepositoryObj.addNewQuestion(defaultQuestion3);
    }

    @Override
    public String createQuestion(String batchName, String questionId, String question) {

        Question returnQuestionUserValue = userQuestionRepositoryObj.findQuestionId(questionId, batchName);
        if(returnQuestionUserValue == null){
            Question newQuestionadd = new Question(batchName, question, questionId,"active");
            userQuestionRepositoryObj.addNewQuestion(newQuestionadd);
            return "Question " + questionId + " is created";
        }else {
         return questionId+" Number question is already available";
        }
    }
//

    @Override
    public String editFeedbackQuestion(String questionId, String newEditedQuestion, String batchName) {
        Question returnQuestionUserValue = userQuestionRepositoryObj.findQuestionId(questionId, batchName);
        if (returnQuestionUserValue != null) {
            if(returnQuestionUserValue.getQuestionStatus().equals("active")){
                returnQuestionUserValue.setQuestion(newEditedQuestion);
                return questionId + " is edited";
            }else{
                return "Question is deleted";
            }
        } else {
            return "Question Id is not Match of " + batchName + " Batch";
        }
    }

    @Override
    public void printAllQuestionOfBatch(String batchName) {

        List<Question> listQuestionList = userQuestionRepositoryObj.getAllBatchesList(batchName);
        for (Question i : listQuestionList) {
            if (i.getBatchName().equals(batchName)) {
                System.out.println(i.getQuestionId() + "  " + i.getQuestion());
            }
        }

    }

    @Override
    public String deleteQuestion(String batchName, String questionId) {

        Question returnQuestionUserValue = userQuestionRepositoryObj.findQuestionId(questionId, batchName);
        if(returnQuestionUserValue != null){
            returnQuestionUserValue.setQuestionStatus("non-active");
            userQuestionRepositoryObj.deleteAnswersOfDeletedQuestion(batchName, questionId);
            return "question number "+questionId+" is deleted";
        }else {
            return "question is not found";
        }
    }

    @Override
    public String askQuestionsFromUser(String userName, String batchName, String userMobNo, UserServiceImpl userServiceObj,
                                     BatchServicesImpl userBatchServiceObj) {
        StudentClass returnUserValue = userServiceObj.fetchbyUserMobNo(userMobNo);
        if (returnUserValue != null) {
            if (returnUserValue.getUserName().equals(userName)) {
                Batch returnBatchValue = userBatchServiceObj.findBatch(batchName);
                if (returnBatchValue != null) {
                    returnBatchValue = userBatchServiceObj.findBatchbyUserName(userName);
                    if (returnBatchValue != null) {
                        List<Question> returnList = userQuestionRepositoryObj.getAllBatchesList(batchName);
                        for (Question i : returnList) {
                            if (i.getBatchName().equals(batchName) && i.getQuestion() != null) {
                                System.out.println(i.getQuestionId() + " " + i.getQuestion());
                                String usersAnswer = sc.nextLine();
                                Question addAnswers = new Question(usersAnswer, userMobNo, batchName, "active");
                                userQuestionRepositoryObj.saveAnswersFromUser(addAnswers);
                                return "Thank you for fill feedback question";
                            }
                        }
                    } else {
                        return "Student not exists in batch " + batchName;
                    }
                } else {
                    return "Batch not exists";
                }
            } else {
                return "Student Name not matched";
            }
        } else {
            return "User not exists";
        }
        return null;
    }

    @Override
    public void showOneStudentAnswerList(String adminName, String studentName, String batchName, String studentMobNo
            , UserServiceImpl userServiceObj, BatchServicesImpl userBatchServiceObj) {
        StudentClass returnAdminUserValue = userServiceObj.fetchUserName(adminName);
        if (returnAdminUserValue != null) {
            if (returnAdminUserValue.getUserRole().equals("admin") || returnAdminUserValue.getUserRole().equals("Admin")) {
                StudentClass returnStudentUserValue = userServiceObj.fetchUserName(studentName);
                if (returnStudentUserValue != null) {
                    if (returnStudentUserValue.getUserRole().equals("student") || returnStudentUserValue.getUserRole().equals("Student")) {
                        Batch returnBatchValue = userBatchServiceObj.findBatchbyUserName(studentName);
                        if (returnBatchValue != null) {
                            if (returnBatchValue.getBatchName().equals(batchName)) {
                                if (returnStudentUserValue.getUsertMobNo().equals(studentMobNo)) {
                                    List<Question> retrunAnswerList = userQuestionRepositoryObj.getAllAnswerOfBatch(batchName);
                                    try {
                                        for (Question i : retrunAnswerList) {
                                            if (i.getStudentMobno().equals(studentMobNo) && i.getBatchName().equals(batchName)) {
                                                System.out.println(returnStudentUserValue.getUserName() + " : " + i.getQuestionsAnswer());
                                            }
                                        }
                                    } catch (NullPointerException nullpointreexception) {
                                        System.out.println(studentName + " Does not feed any feedback questions");
                                    }
                                } else {
                                    System.out.println("Mobile Number not match");
                                }
                            } else {
                                System.out.println("Batch Name does Not match");
                            }
                        } else {
                            System.out.println(studentName + " is not Assigned in any Batch");
                        }
                    } else {
                        System.out.println(studentName + " is not a student");
                    }
                } else {
                    System.out.println(studentName + " does not Exists");
                }
            } else {
                System.out.println(adminName + " is Not an ADMIN");
            }
        } else {
            System.out.println(adminName + " is Not Exists");
        }
    }

    @Override
    public void answerListBatchWise(String adminName, String batchName, UserServiceImpl userServiceObj,
                                    BatchServicesImpl userBatchServiceObj) {
        StudentClass returnAdminUserValue = userServiceObj.fetchUserName(adminName);
        if (returnAdminUserValue != null) {
            if (returnAdminUserValue.getUserRole().equals("admin") || returnAdminUserValue.getUserRole().equals("Admin")) {
                List<Question> retrunAnswerList = userQuestionRepositoryObj.getAllAnswerOfBatch(batchName);
                if (retrunAnswerList != null) {
                    for (Question i : retrunAnswerList) {
                        StudentClass returnStudentUserValue = userServiceObj.fetchbyUserMobNo(i.getStudentMobno());
                        System.out.println(returnStudentUserValue.getUserName() + " : " + i.getQuestionsAnswer());
                    }
                } else {
                    System.out.println("No one feed feedback questions");
                }
            } else {
                System.out.println("User is not admin");
            }
        } else {
            System.out.println("Admin user are not exists");
        }
    }
}


