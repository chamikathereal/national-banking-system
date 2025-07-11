package lk.nationalbanking.nbs.core.util;

public class AuditContext {

    private static final ThreadLocal<String> details = new ThreadLocal<>();

    public static void setDetails(String value) {
        details.set(value);
    }

    public static String getDetails() {
        return details.get();
    }

    public static void clear() {
        details.remove();
    }
}
