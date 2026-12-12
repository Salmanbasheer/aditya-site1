package com.aditya.portal;

public class JoiningApplication {
    private String applicationId;
    private String joiningType;
    private String fullName;
    private String email;
    private String phone;
    private String program;
    private String qualification;
    private String preferredDate;
    private String notes;

    public JoiningApplication(String applicationId, String joiningType, String fullName, String email,
                              String phone, String program, String qualification, String preferredDate, String notes) {
        this.applicationId = applicationId;
        this.joiningType = joiningType;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
        this.program = program;
        this.qualification = qualification;
        this.preferredDate = preferredDate;
        this.notes = notes;
    }

    public String getApplicationId() { return applicationId; }
    public String getJoiningType() { return joiningType; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getProgram() { return program; }
    public String getQualification() { return qualification; }
    public String getPreferredDate() { return preferredDate; }
    public String getNotes() { return notes; }
}
