package com.nextstep.model;

import java.time.LocalDateTime;

public class Application {
    private int id;
    private int studentId;
    private int jobId;
    private ApplicationStatus status = ApplicationStatus.APPLIED;
    private LocalDateTime appliedAt;
    private String studentName;
    private String studentRollNumber;
    private String jobTitle;
    private String companyName;

    public Application() {}

    public Application(int studentId, int jobId) {
        this.studentId = studentId;
        this.jobId = jobId;
    }

    public Application(int id, int studentId, int jobId, ApplicationStatus status, LocalDateTime appliedAt) {
        this(studentId, jobId);
        this.id = id;
        this.status = status;
        this.appliedAt = appliedAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }

    public int getJobId() { return jobId; }
    public void setJobId(int jobId) { this.jobId = jobId; }

    public ApplicationStatus getStatus() { return status; }
    public void setStatus(ApplicationStatus status) { this.status = status; }

    public LocalDateTime getAppliedAt() { return appliedAt; }
    public void setAppliedAt(LocalDateTime appliedAt) { this.appliedAt = appliedAt; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStudentRollNumber() { return studentRollNumber; }
    public void setStudentRollNumber(String studentRollNumber) { this.studentRollNumber = studentRollNumber; }

    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    @Override
    public String toString() {
        return "Application{id=" + id + ", studentId=" + studentId + ", jobId=" + jobId + ", status=" + status + "}";
    }
}
