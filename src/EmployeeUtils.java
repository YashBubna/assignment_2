public class EmployeeUtils {
    public static boolean validateID(String id) {
        if (id.length() != 5) return false;
        for (char ch : id.toCharArray()) {
            if (!Character.isDigit(ch)) return false;
        }
        return true;
    }
}
