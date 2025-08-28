package feedbackSystem.FeedbackModels;

public class StudentClass {
    private String userName;
    private String userMobNo;
    private String userRole;
    private String userpassword;

    public StudentClass(String userName, String userMobNo, String userpassword, String userRole) {
        this.userName = userName;
        this.userMobNo = userMobNo;
        this.userRole = userRole;
        this.userpassword = userpassword;

    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUsertMobNo() {
        return userMobNo;
    }

    public void setUsertMobNo(String usertMobNo) {
        userMobNo = usertMobNo;
    }

    public String getUserRole() {
        return userRole;
    }

    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }
    public String getUserpassword() {
        return userpassword;
    }

    public void setUserpassword(String userpassword) {
        this.userpassword = userpassword;
    }

}
