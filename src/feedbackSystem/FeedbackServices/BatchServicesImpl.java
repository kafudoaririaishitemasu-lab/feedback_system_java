package feedbackSystem.FeedbackServices;

import feedbackSystem.FeedbackModels.Batch;
import feedbackSystem.FeedbackModels.StudentClass;
import feedbackSystem.FeedbackRepositories.BatchRepositoryImpl;

import java.util.ArrayList;
import java.util.List;

public class BatchServicesImpl implements BatchServices{

    BatchRepositoryImpl batchRepositoryObj = new BatchRepositoryImpl();

    @Override
    public String assignBatch(String adminUserName, String studentName, String studentMobNo, String batchName, UserServiceImpl userServiceObj) {
                StudentClass returnUser = userServiceObj.fetchbyUserMobNo(studentMobNo);
                if(returnUser != null){
                    if(returnUser.getUserName().equals(studentName)) {
                        if (returnUser.getUserRole().equals("student")) {
                            Batch returnBatchValue = findBatch(batchName);
                            if (returnBatchValue != null) {
                                Batch newStudentAssign = new Batch(batchName, studentName);
                                batchRepositoryObj.addBatch(newStudentAssign);
                                return studentName + " Assigned in "+batchName;
                            } else {
                                return batchName+" Batch does not exist";
                            }
                        } else {
                            return "This is an admin therefore it can not be assign in any batchName";
                        }
                    }else{
                        return "Student name and mobile number does'nt match";
                    }
                }else{
                    return "The student is not Exists";
                }
    }

    @Override
    public List<Batch> getAllBatches() {
        return batchRepositoryObj.getAllBatches();
    }

    @Override
    public List<Batch> getAllStudentsOfBatch(String adminName) {
        return batchRepositoryObj.getAllStudentsOfBatch(adminName);
    }
//Todo delete this method
    @Override
    public String createBatch(String adminName, String batchName ,QuestionServiceImpl userQuestionServiceObj) {
                Batch returnBatchValue = batchRepositoryObj.findBatch(batchName);
        System.out.println(adminName);
                if(returnBatchValue == null){
                    Batch newBatch = new Batch(adminName,batchName,"active");
                    batchRepositoryObj.addBatch(newBatch);
                    userQuestionServiceObj.setDefaultQuestion(batchName);
                    return "Batch " +batchName+" created";
                }
                else{
                    return "Batch already exists";
                }
    }

    @Override
    public String validateAdminsBatchOrNot(String adminName, String batchName) {
        Batch checkBatchExistence = batchRepositoryObj.findBatch(batchName);
        if(checkBatchExistence != null){
            Batch returnBatchValue = batchRepositoryObj.findBatchbyAdminName(adminName);
                if(returnBatchValue != null){
                    return "true";
                }else{
                return "You are Not an admin of this BATCH";
            }
        }else{
            return "Batch not Found";
        }

    }

    @Override
    public Batch checkAdminofBatch(String adminName) {
        List<Batch> returnBatch = batchRepositoryObj.checkAdminofBatch();
        for(Batch i : returnBatch){
            if(i.getAdminName().equals(adminName))
            {
                return i;
            }
        }
        return null;
    }

    @Override
    public Batch findBatch(String batchName){
        return batchRepositoryObj.findBatch(batchName);
    }

    @Override
    public Batch findBatchbyUserName(String userName) {
        return  batchRepositoryObj.findBatchbyUserName(userName);
    }

    @Override
    public Batch findBatchbyAdminName(String adminName) {
        return  batchRepositoryObj.findBatchbyAdminName(adminName);    }

    @Override
    public List<Batch> getBatchList(String batchName) {
        List<Batch> returnList =  batchRepositoryObj.fetchBatchStudentList(batchName);
        for(Batch i : returnList){
            if(i.getBatchName().equals(batchName)){
                return returnList;
            }
        }
        return null;
    }

    @Override
    public boolean showBatchStudents(String adminName , String batchName,UserServiceImpl userServiceObj) {
        StudentClass returnUserValue = userServiceObj.fetchUserName(adminName);
        if(returnUserValue != null){
            if(returnUserValue.getUserRole().equals("Admin") || returnUserValue.getUserRole().equals("admin")){
                Batch returnBatchValue = batchRepositoryObj.findBatch(batchName);
                if(returnBatchValue != null){
                    List<Batch> fetchedStudentList = batchRepositoryObj.fetchBatchStudentList(batchName);
                    for(Batch i : fetchedStudentList){
                        if(i.getBatchName().equals(batchName) && i.getStudentName() != null){
                            System.out.println(i.getStudentName());
                        }
                    }
                    return true;
                }
                else {
                    System.out.println("Batch not exists");
                }
            }else{
                System.out.println("User is not an admin");
            }
        }else{
            System.out.println("Admin is not exists");
        }

        return false;
    }

}
