package feedbackSystem.FeedbackModels;

import feedbackSystem.Controller.Controller;
import feedbackSystem.FeedbackServices.HelperForValidating;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Uiclient {
    Controller user = new Controller();
    HelperForValidating validationUser = new HelperForValidating();
    Scanner sc = new Scanner(System.in);

    void firstMethod() {
        int option = 0;
            System.out.println("1 for SignUp");
            System.out.println("2 for SignIn");
            try{
                option = sc.nextInt();
            }catch(InputMismatchException inputMismatchException){
                System.out.println("");
            }
        sc.nextLine();
            if(option == 0){
                firstMethod();
            }
            else if (option == 1) {
                System.out.println("Enter your Name");
                String userName = sc.nextLine();
                boolean returnVaidationofUserName = validationUser.validateUerName(userName);
                if (returnVaidationofUserName == false) {
                    while (returnVaidationofUserName == false) {
                        System.out.println("Please Enter valid name must 5 character or 1 for Quit");
                        userName = sc.nextLine();
                        if (userName == "1") {
                            firstMethod();
                        } else {
                            returnVaidationofUserName = validationUser.validateUerName(userName);
                        }
                    }
                }

                System.out.println("Enter Your Mobile Number");
                String userPhoneNumber = sc.nextLine();
                boolean returnUserPhoneValidation = validationUser.validateUserPhoneNUmber(userPhoneNumber);
                if (returnUserPhoneValidation == false) {
                    while (returnUserPhoneValidation == false) {
                        System.out.println("Please Enter valid Mobile Number or 1 for Quit");
                        userPhoneNumber = sc.nextLine();
                        if (userPhoneNumber == "1") {
                            firstMethod();
                        } else {
                            returnUserPhoneValidation = validationUser.validateUserPhoneNUmber(userPhoneNumber);
                        }
                    }
                }

                System.out.println("Create Password");
                String userPassword = sc.nextLine();
                boolean returnPasswordValidation = validationUser.validateUserPassword(userPassword);
                if (returnPasswordValidation == false) {
                    while (returnPasswordValidation == false) {
                        System.out.println("Enter must 8 characters or 1 for Quit");
                        userPhoneNumber = sc.nextLine();
                        if (userPhoneNumber == "1") {
                            firstMethod();
                        } else {
                            returnPasswordValidation = validationUser.validateUserPassword(userPassword);
                        }
                    }
                }


                System.out.println("Enter Your Role , SignUp as Admin/Student");
                String userRole = sc.nextLine();
                boolean returnUserRoleValidation = validationUser.validateUserRole(userRole);
                if (returnUserRoleValidation == false) {
                    while (returnUserRoleValidation == false) {
                        System.out.println("Please Enter valid Role or 1 for Quit");
                        userRole = sc.nextLine();
                        if (userRole == "1") {
                            firstMethod();
                        } else {
                            returnUserRoleValidation = validationUser.validateUserRole(userRole);
                        }
                    }
                }

                if (user.signup(userName, userPhoneNumber, userPassword, userRole)) {
                    System.out.println("Registration Successfull");
                    firstMethod();
                }
            } else if (option == 2) {
                System.out.println("Enter your Phone Number");
                String userPhoneNumber = sc.nextLine();
                System.out.println("Enter your password");
                String userPassword = sc.nextLine();
                StudentClass returnSignInValue = user.signIn(userPhoneNumber, userPassword);
                if (returnSignInValue != null) {
                    if (returnSignInValue.getUserRole().equals("admin")) {
                        adminWorksMethod(returnSignInValue);
                    } else if (returnSignInValue.getUserRole().equals("student")) {
                        studentWorksMethod(returnSignInValue);
                    }
                } else {
                    System.out.println("Wrong Username or Password");
                    firstMethod();
                }
            } else {
                System.out.println("Wrong Option");
                firstMethod();
            }
    }

    private void studentWorksMethod(StudentClass studentUser) {
            int option = 0;
            System.out.println("1 for Fill Feedback Questions");
            System.out.println("2 for Sign-out");
             try{
                 option = sc.nextInt();
             }catch (InputMismatchException inputMismatchException){
                 System.out.println("");
             }
            sc.nextLine();
             if(option == 0){
                 studentWorksMethod(studentUser);
             }
            else if (option == 1) {
                System.out.println("Enter your Name");
                String studentName = sc.nextLine();
                boolean returnVaidationofUserName = validationUser.validateUerName(studentName);
                if (returnVaidationofUserName == false) {
                    while (returnVaidationofUserName == false) {
                        System.out.println("Please Enter valid name must 5 character or 1 for Quit");
                        studentName = sc.nextLine();
                        if (studentName == "1") {
                            studentWorksMethod(studentUser);
                        } else {
                            returnVaidationofUserName = validationUser.validateUerName(studentName);
                        }
                    }
                }

                System.out.println("Enter Your Mobile Number");
                String studentPhoneNumber = sc.nextLine();
                boolean returnUserPhoneValidation = validationUser.validateUserPhoneNUmber(studentPhoneNumber);
                if (returnUserPhoneValidation == false) {
                    while (returnUserPhoneValidation == false) {
                        System.out.println("Please Enter valid Mobile Number or 1 for Quit");
                        studentPhoneNumber = sc.nextLine();
                        if (studentPhoneNumber == "1") {
                            studentWorksMethod(studentUser);
                        } else {
                            returnUserPhoneValidation = validationUser.validateUserPhoneNUmber(studentPhoneNumber);
                        }
                    }
                }

                System.out.println("Enter Batch Name");
                String batchName = sc.nextLine();
                boolean returnBatchNameValidation = validationUser.validateBatchName(batchName);
                if (returnBatchNameValidation == false) {
                    while (returnBatchNameValidation == false) {
                        System.out.println("please enter Valid Batch Name or 1 for Quit");
                        batchName = sc.nextLine();
                        if (batchName == "1") {
                            studentWorksMethod(studentUser);
                        } else {
                            returnBatchNameValidation = validationUser.validateBatchName(batchName);
                        }
                    }
                }
                user.askQuestions(studentName, batchName, studentPhoneNumber);
            } else if (option == 2) {
                firstMethod();
            } else {
                System.out.println("There are only two option");
                firstMethod();
            }
    }

    public void adminWorksMethod(StudentClass adminUser) {
        int option = 0;
        System.out.println("1 for create batch");
        System.out.println("2 for assign batch Students");
        System.out.println("3 for Show All Students of Batch");
        System.out.println("4 for create Feedback Question");
        System.out.println("5 for print Feedback Question");
        System.out.println("6 for edit Feedback Question");
        System.out.println("7 for delete batch Question");
        System.out.println("8 for Sign-out");
        try {
            option = sc.nextInt();
        }catch (InputMismatchException inputMismatchException){
            System.out.println("");
        }
            sc.nextLine();
        if(option == 0){
            adminWorksMethod(adminUser);
        }
           else if (option == 1) {
            System.out.println("Enter Batch Name");
            String batchName = sc.nextLine();
            boolean returnBatchNameValidation = validationUser.validateBatchName(batchName);
            if (returnBatchNameValidation == false) {
                while (returnBatchNameValidation == false) {
                    System.out.println("please enter Valid Batch Name or 1 for Quit");
                    batchName = sc.nextLine();
                    if (batchName == "1") {
                        adminWorksMethod(adminUser);
                    } else {
                        returnBatchNameValidation = validationUser.validateBatchName(batchName);
                    }
                }
            }
            System.out.println(user.createBatch(adminUser.getUserName(), batchName));
            adminWorksMethod(adminUser);
        } else if (option == 2) {
            List<Batch> returnBatchList = user.showAllBatches();
            if (returnBatchList != null) {
                System.out.println("Enter Student Name");
                String studentName = sc.nextLine();
                System.out.println("Enter Student Phone Number");
                String studentPhoneNumber = sc.nextLine();
                System.out.println("Enter which batch you assign for " + studentName);
                System.out.print("BATCHES : ");
                for (Batch batches : returnBatchList) {
                    if (batches.getAdminName().equals(adminUser.getUserName())) {
                        System.out.print(batches.getBatchName() + "  ");
                    }
                }
                System.out.println();
                String batchName = sc.nextLine();
                System.out.println(user.assignBatch(adminUser.getUserName(), studentName, studentPhoneNumber, batchName));
                adminWorksMethod(adminUser);
            } else {
                System.out.println("No one Batch Exists");
                adminWorksMethod(adminUser);
            }
        } else if (option == 3) {
            boolean checkBatcesExistorNot = validationUser.showAllBatches(adminUser.getUserName());
            if (checkBatcesExistorNot == true) {
                System.out.println("Enter Batch Name");
                String batchName = sc.nextLine();
                boolean returnBatchNameValidation = validationUser.validateBatchName(batchName);
                if (returnBatchNameValidation == false) {
                    while (returnBatchNameValidation == false) {
                        System.out.println("please enter Valid Batch Name or 1 for Quit");
                        batchName = sc.nextLine();
                        if (batchName == "1") {
                            adminWorksMethod(adminUser);
                        } else {
                            returnBatchNameValidation = validationUser.validateBatchName(batchName);
                        }
                    }
                }
                List<Batch> returnStudentListInBatch = user.getAllStudentsOfBatch(adminUser.getUserName());
                if(returnStudentListInBatch != null){
                    for (Batch batches : returnStudentListInBatch) {
                        if (batches.getBatchName().equals(batchName) || batches.getStudentName() != null) {
                            System.out.println(batches.getStudentName());
                        }
                    }
                    adminWorksMethod(adminUser);
                }else{
                    System.out.println("No one Student in "+batchName);
                }
            }else {
                System.out.println("No one Batch Exists");
                adminWorksMethod(adminUser);
            }
        } else if (option == 4) {
            boolean checkBatcesExistorNot = validationUser.showAllBatches(adminUser.getUserName());
            if (checkBatcesExistorNot == true) {
                System.out.println("For which batch do you want to create feedback question");
                String batchName = sc.nextLine();
                String returnBatcValue = user.validateAdminsBatchOrNot(adminUser.getUserName(), batchName);
                if (returnBatcValue == "true") {
                    System.out.println("Enter Question Number , first 3 already add you should start from question no " +
                            "4 or other question Id");
                    String questionId = sc.nextLine();
                    System.out.println("Type your QUESTION");
                    String question = sc.nextLine();
                    System.out.println(user.createFeedbackQuestion(batchName, questionId, question));
                    adminWorksMethod(adminUser);
                } else {
                    System.out.println(returnBatcValue);
                    adminWorksMethod(adminUser);
                }
            }else {
                System.out.println("No one Batch Exists");
                adminWorksMethod(adminUser);
            }
    } else if(option==5)
    {
        boolean checkBatcesExistorNot = validationUser.showAllBatches(adminUser.getUserName());
        if (checkBatcesExistorNot == true) {
            System.out.println("Which batch's feedback question do you want to see");
            String batchName = sc.nextLine();
            String returnBatcValue = user.validateAdminsBatchOrNot(adminUser.getUserName(), batchName);
            if (returnBatcValue == "true") {
                user.printFeedbackQuestion(batchName);
                adminWorksMethod(adminUser);
            } else {
                System.out.println(returnBatcValue);
                adminWorksMethod(adminUser);
            }
        }else {
            System.out.println("No one Batch Exists");
            adminWorksMethod(adminUser);
        }
    }else if(option==6)
    {
//            "6 for edit Feedback Question"
        boolean checkBatcesExistorNot = validationUser.showAllBatches(adminUser.getUserName());
        if (checkBatcesExistorNot == true) {
            System.out.println("Enter the name of the batch whose question you want to edit");
            String batchName = sc.nextLine();
            String returnBatcValue = user.validateAdminsBatchOrNot(adminUser.getUserName(),batchName);
            if (returnBatcValue == "true") {
                System.out.println("Enter Question ID");
                String questionId = sc.nextLine();
                System.out.println("Enter new Question");
                String newEditedQuestion = sc.nextLine();
                System.out.println(user.editFeedbackQuestion(questionId, newEditedQuestion, batchName));
                adminWorksMethod(adminUser);
            } else {
                System.out.println(returnBatcValue);
                adminWorksMethod(adminUser);
            }
            System.out.println("No one Batch Exists");
            adminWorksMethod(adminUser);
        }
    } else if (option == 7) {
//            "7 for delete batch Question"
            boolean checkBatcesExistorNot = validationUser.showAllBatches(adminUser.getUserName());
            if (checkBatcesExistorNot == true) {
                System.out.println("Enter the name of the batch whose question you want to delete");
                String batchName = sc.nextLine();
                String returnBatcValue = user.validateAdminsBatchOrNot(adminUser.getUserName(),batchName);
                if (returnBatcValue == "true") {
                    System.out.println("Enter Question ID");
                    String questionId = sc.nextLine();
                    System.out.println();
                    user.deleteFeedbackQuestion(adminUser.getUserName(),batchName);
                    adminWorksMethod(adminUser);
                }
            }else {
                System.out.println("No one Batch Exists");
                adminWorksMethod(adminUser);
            }
        } else if (option == 8) {
            firstMethod();
        }else {
            try{
                throw new NumberFormatException();
            }catch (NumberFormatException numberFormatException){
                System.out.println("Please Enter Valid Options");
            }
        }
    }


    public static void main(String[] args) {
//
//        Controller user = new Controller();
        Uiclient obj = new Uiclient();
        obj.firstMethod();

//        Signup done *
//        SignIn done *
//        createBatch done *
//        AsssignBatch done *
//        ShowBatchStudents done *
//        PrintFeedbackQuestion done *
//        CreateFeedbackQuestion done *
//        EditFeedbackQuestion done *
//        deleteFeedbackQuestion done *
//        AskQuestionsFromStudents # pending



//        individualStudentAnsweeList
//        System.out.println();
//        user.oneStudentAnswersList("Ayush", "kruka", "Cage1", "98346");

//        StudentAnswerListBatchWise
//        System.out.println();
//        user.answerListBatchWise("Ayush", "Cage1");
    }
}
