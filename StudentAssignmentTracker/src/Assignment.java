// Assignment.java
public class Assignment {
    public String assignmentId;
    public String title;
    public String description;
    public String submittedBy;
    public int priority;
    public String status;

    public Assignment(String assignmentId, String title, String description, String submittedBy, int priority, String status) {
        this.assignmentId = assignmentId;
        this.title = title;
        this.description = description;
        this.submittedBy = submittedBy;
        this.priority = priority;
        this.status = status;
    }

    @Override
    public String toString() {
        return assignmentId + " | " + title + " | " + submittedBy + " | Priority: " + priority + " | Status: " + status;
    }
}
