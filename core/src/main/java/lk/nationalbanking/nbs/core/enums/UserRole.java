package lk.nationalbanking.nbs.core.enums;

import jakarta.servlet.http.HttpServletRequest;

public enum UserRole {
    ADMIN("ADMIN", "/admin/admin_dashboard.jsp"),
    STAFF("STAFF", "/staff_dashboard.jsp"),
    CUSTOMER("CUSTOMER", "/user/dashboard.jsp");

    private final String roleName;
    private final String redirectPath;

    UserRole(String roleName, String redirectPath) {
        this.roleName = roleName;
        this.redirectPath = redirectPath;
    }

    public String getRoleName() {
        return roleName;
    }

    public String getRedirectPath() {
        return redirectPath;
    }

    public static UserRole fromRequest(HttpServletRequest request) {
        for (UserRole role : values()) {
            if (request.isUserInRole(role.roleName)) {
                return role;
            }
        }
        return null;
    }
}

