package com.example.ems.entity;

public enum Role {
    ROLE_ADMIN("Admin", "Full system administration, user management, and audit logs"),
    ROLE_HR("HR", "Employee onboarding, profile updates, department & compensation management"),
    ROLE_MANAGER("Manager", "Team supervision, project assignments, performance reviews, and approvals"),
    ROLE_EMPLOYEE("Employee", "Personal profile, task tracking, leave requests, and attendance");

    private final String displayName;
    private final String description;

    Role(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() {
        return displayName;
    }

    public String getDescription() {
        return description;
    }
}
