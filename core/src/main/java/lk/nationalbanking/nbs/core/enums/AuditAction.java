package lk.nationalbanking.nbs.core.enums;

public enum AuditAction {
    LOGIN("LOGIN"),
    MANUAL_TRANSACTION("MANUAL TRANSACTION"),
    SCHEDULED_TRANSACTION("SCHEDULED TRANSACTION"),
    INTEREST_CREDIT("INTEREST CREDIT"),
    ACCOUNT_CREATED("ACCOUNT CREATED"),
    USER_REGISTERED("USER REGISTERED"),
    PROFILE_UPDATED("PROFILE UPDATED"),
    ADMIN_EDIT("ADMIN EDIT"),
    LOGOUT("LOGOUT");
    // Add more actions as needed

    private final String label;

    AuditAction(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
