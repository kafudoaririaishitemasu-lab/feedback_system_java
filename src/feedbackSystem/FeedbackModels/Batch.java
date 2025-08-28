package feedbackSystem.FeedbackModels;

public class Batch {
    private String batchName;

    private String studentName;
    private String adminName;
    private String batchStatus;



    public Batch(String adminName ,String batchName,String batchStatus) {
        this.adminName = adminName;
        this.batchName = batchName;
        this.batchStatus = batchStatus;
    }

    public Batch(String batchName, String studentName) {
        this.batchName = batchName;
        this.studentName = studentName;
    }

    public String getAdminName() {
        return adminName;
    }

    public void setAdminName(String adminName) {
        this.adminName = adminName;
    }

    public String getBatchName() {
        return batchName;
    }

    public void setBatchName(String batchName) {
        this.batchName = batchName;
    }
    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getBatchStatus() {
        return batchStatus;
    }

    public void setBatchStatus(String batchStatus) {
        this.batchStatus = batchStatus;
    }
}
