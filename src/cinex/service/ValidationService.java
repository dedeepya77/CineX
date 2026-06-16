package cinex.service;

public class ValidationService {
    
    public static boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) return false;
        return email.contains("@") && email.contains(".") && 
               email.indexOf("@") > 0 && email.lastIndexOf(".") > email.indexOf("@");
    }
    
    public static boolean isValidIndianPhone(String phone) {
        if (phone == null || phone.length() != 10) return false;
        for (int i = 0; i < phone.length(); i++) {
            if (!Character.isDigit(phone.charAt(i))) return false;
        }
        char first = phone.charAt(0);
        return first == '6' || first == '7' || first == '8' || first == '9';
    }
    
    public static int generateOTP() {
        return 1000 + (int)(Math.random() * 9000);
    }
    
    public static String getEmailError(String email) {
        if (email == null || email.isEmpty()) return "Email cannot be empty";
        if (!email.contains("@")) return "Email must contain @";
        if (!email.contains(".")) return "Email must contain .";
        if (email.indexOf("@") == 0) return "Email cannot start with @";
        if (email.lastIndexOf(".") < email.indexOf("@")) return "Invalid email format";
        return null;
    }
    
    public static String getPhoneError(String phone) {
        if (phone == null || phone.isEmpty()) return "Phone cannot be empty";
        if (phone.length() != 10) return "Phone must be 10 digits";
        for (char c : phone.toCharArray()) {
            if (!Character.isDigit(c)) return "Phone must contain only digits";
        }
        char first = phone.charAt(0);
        if (first != '6' && first != '7' && first != '8' && first != '9') {
            return "Phone must start with 6, 7, 8 or 9";
        }
        return null;
    }
}