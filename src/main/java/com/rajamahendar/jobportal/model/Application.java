package com.rajamahendar.jobportal.model;

import java.sql.Timestamp;

public class Application {

    public static final String APPLIED = "APPLIED";
    public static final String SHORTLISTED = "SHORTLISTED";
    public static final String REJECTED = "REJECTED";

    private int id;
    private int jobId;
    private int seekerId;
    private String status;
    private Timestamp appliedAt;

    // Filled in by the join queries
    private String jobTitle;
    private String company;
    private String seekerName;
    private String seekerEmail;

    public static boolean isValidStatus(String s) {
        return APPLIED.equals(s) || SHORTLISTED.equals(s) || REJECTED.equals(s);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getJobId() { return jobId; }
    public void setJobId(int jobId) { this.jobId = jobId; }
    public int getSeekerId() { return seekerId; }
    public void setSeekerId(int seekerId) { this.seekerId = seekerId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Timestamp getAppliedAt() { return appliedAt; }
    public void setAppliedAt(Timestamp appliedAt) { this.appliedAt = appliedAt; }
    public String getJobTitle() { return jobTitle; }
    public void setJobTitle(String jobTitle) { this.jobTitle = jobTitle; }
    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }
    public String getSeekerName() { return seekerName; }
    public void setSeekerName(String seekerName) { this.seekerName = seekerName; }
    public String getSeekerEmail() { return seekerEmail; }
    public void setSeekerEmail(String seekerEmail) { this.seekerEmail = seekerEmail; }
}
