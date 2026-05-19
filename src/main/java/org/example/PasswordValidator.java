package org.example;

public class PasswordValidator {
    private static final String specialChars = "!@#$%^&*()-_+=<>?";

public static boolean validate(String password) {
        if (password == null || password.length() < 8) {                    // N1 [D1]
            return false;                                                   // N2
        }

        boolean hasDigit = false;                                           // N3
        boolean hasUpper = false;                                           // N3
        boolean hasSpecial = false;                                         // N3

        for (int i = 0; i < password.length(); i++) {                       // N4 [D2]
            char c = password.charAt(i);                                    // N5
            if (Character.isDigit(c)) {                                     // N6 [D3]
                hasDigit = true;                                            // N7
            } else if (Character.isUpperCase(c)) {                          // N8 [D4]
                hasUpper = true;                                            // N9
            } else if (specialChars.indexOf(c) >= 0) {                      // N10 [D5]
                hasSpecial = true;                                          // N11
            }
        }

        if (hasDigit && hasUpper && hasSpecial) {                           // N12 [D6]
            return true;                                                    // N13
        }
        return false;                                                       // N14
    }
}