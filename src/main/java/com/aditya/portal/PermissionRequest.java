package com.aditya.portal;

public class PermissionRequest {
    private String role;
    private String applicantId;
    private String fullName;
    private String department;
    private String permissionType;
    private String date;
    private String reason;

    public PermissionRequest(String role, String applicantId, String fullName, String department,
                             String permissionType, String date, String reason) {
        this.role = role;
        this.applicantId = applicantId;
        this.fullName = fullName;
        this.department = department;
        this.permissionType = permissionType;
        this.date = date;
        this.reason = reason;
    }

    public String getRole() { return role; }
    public String getApplicantId() { return applicantId; }
    public String getFullName() { return fullName; }
    public String getDepartment() { return department; }
    public String getPermissionType() { return permissionType; }
    public String getDate() { return date; }
    public String getReason() { return reason; }
}
