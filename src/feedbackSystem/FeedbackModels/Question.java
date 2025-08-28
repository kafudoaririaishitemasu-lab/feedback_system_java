package feedbackSystem.FeedbackModels;

public class Question {
    private String question;
    private String questionId;
    private String questionStatus;

    public Question( String batchName, String question, String questionId, String questionStatus) {
        this.question = question;
        this.questionId = questionId;
        this.batchName = batchName;
        this.questionStatus = questionStatus;
    }

    private String batchName;
    private String QuestionsAnswer;
    private String studentMobno;

    public Question(String questionsAnswer, String studentMobno, String batchName,String questionId, String questionStatus) {
        this.QuestionsAnswer = questionsAnswer;
        this.studentMobno = studentMobno;
        this.batchName = batchName;
        this.questionId = questionId;
        this.questionStatus = questionStatus;

    }

    public String getStudentMobno() {
        return studentMobno;
    }

    public void setStudentMobno(String studentMobno) {
        this.studentMobno = studentMobno;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public String getQuestionId() {
        return questionId;
    }

    public void setQuestionId(String questionId) {
        this.questionId = questionId;
    }

    public String getQuestionsAnswer() {
        return QuestionsAnswer;
    }

    public void setQuestionsAnswer(String questionsAnswer) {
        QuestionsAnswer = questionsAnswer;
    }

    public String getBatchName() {
        return batchName;
    }

    public void setBatchName(String batchName) {
        this.batchName = batchName;
    }

    public String getQuestionStatus() {
        return questionStatus;
    }

    public void setQuestionStatus(String questionStatus) {
        this.questionStatus = questionStatus;
    }
}
