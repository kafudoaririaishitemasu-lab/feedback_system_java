package feedbackSystem.FeedbackServices;

import feedbackSystem.Controller.Controller;
import feedbackSystem.FeedbackModels.Batch;

import java.util.List;

public class HelperForValidating {
    Controller user = new Controller();

    public boolean validateUserPhoneNUmber(String userPhoneNumber) {
        int lengthOfUserPhoneNumber = userPhoneNumber.length();
        boolean checkValue;
        try {
            Double.parseDouble(userPhoneNumber);
            checkValue = true;
        } catch (NumberFormatException e) {
            checkValue = false;
        }
        if (checkValue == false) {
            return false;
        } else if (lengthOfUserPhoneNumber == 10) {
            return true;
        } else {
            return false;
        }

    }

    public boolean validateUerName(String userName) {
        String trimmedStr = userName.trim();
        if(trimmedStr.isEmpty()){
            return false;
        }else{
            int spaceCount = 0;
            int characterCount = 0;
            for (char c : userName.toCharArray()) {
                if (c == ' ') {
                    spaceCount++;
                }
                else{
                    characterCount++;
                }
            }
            if(characterCount >= 5){
                return true;
            }
        }
    return false;
    }

    public boolean validateUserPassword(String userPassword) {
        String trimmedStr = userPassword.trim();
            int characterCount = trimmedStr.length();
            if(characterCount >= 8){
                return true;
            }else {
                return false;
            }

    }

    public boolean validateUserRole(String userRole) {
        String trimmedStr = userRole.trim();
        String lowercaseValueofRole = trimmedStr.toLowerCase();
        if(trimmedStr.isEmpty()){
            return false;
        }else if(lowercaseValueofRole.equals("admin") || lowercaseValueofRole.equals("student")){
            return true;
        }
        return false;
    }


    public boolean validateBatchName(String batchName) {
        String trimmedStr = batchName.trim();
        if(trimmedStr.isEmpty()){
            return false;
        }else{
            return true;
        }
    }
    public boolean showAllBatches(String adminName) {
        List<Batch> returnBatchList = user.showAllBatches();
        System.out.println(adminName);
        if (returnBatchList != null) {
            System.out.print("BATCHES : ");
            for (Batch batches : returnBatchList) {
                if (batches.getAdminName().equals(adminName)) {
                    System.out.print(batches.getBatchName() + "  ");
                }
            }
            System.out.println();
            return true;
        }else {
            return false;
        }
    }
}

