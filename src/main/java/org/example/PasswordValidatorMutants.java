package org.example;

public class PasswordValidatorMutants {
    private static final String specialChars = "!@#$%^&*()-_+=<>?";


    /*

        Mutant echivalent: condiția de lungime
        Original: password.length() < 8
        Mutant: password.length() <= 7
        Ambele condiții sunt echivalente, deoarece < 8 și <= 7 au același efect.

    */

    public static boolean validateEquivalentMutant(String password) {
        if (password == null || password.length() <= 7) {  
            return false;
        }

        boolean hasDigit = false;
        boolean hasUpper = false;
        boolean hasSpecial = false;

        for (int i = 0; i < password.length(); i++) {                      
            char c = password.charAt(i);
            if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (Character.isUpperCase(c)) {                       
                hasUpper = true;
            } else if (specialChars.indexOf(c) >= 0) {                     
                hasSpecial = true;
            }
        }

        if (hasDigit && hasUpper && hasSpecial) {                          
            return true;
        }
        return false;
    }


    /*

        Mutant ne-echivalent care este omorat de teste
        Original: password.length() < 8
        Mutant: password.length() < 6
        Acest mutant este ne-echivalent deoarece schimbă semnificativ cerința de lungime a parolei.
    */
    
    public static boolean validateKilledMutant(String password) {        
        if (password == null || password.length() < 9) {  
            return false;
        }

        boolean hasDigit = false;
        boolean hasUpper = false;
        boolean hasSpecial = false;

        for (int i = 0; i < password.length(); i++) {                       
            char c = password.charAt(i);
            if (Character.isDigit(c)) {                                    
                hasDigit = true;
            } else if (Character.isUpperCase(c)) {                          
                hasUpper = true;
            } else if (specialChars.indexOf(c) >= 0) {                      
                hasSpecial = true;
            }
        }

        if (hasDigit || hasUpper || hasSpecial) {                           
            return true;
        }
        return false;
    }

    /*

        Mutant ne-echivalent care NU este omorat de teste
        Original: password.length() < 8
        Mutant: password.length() < 6
        Ambele condiții sunt echivalente, deoarece < 8 și < 9 au același efect.

    */

    public static boolean validateSurvivingMutant(String password) {        
        if (password == null || password.length() < 6) {  
            return false;
        }

        boolean hasDigit = false;
        boolean hasUpper = false;
        boolean hasSpecial = false;

        for (int i = 0; i < password.length(); i++) {                       
            char c = password.charAt(i);
            if (Character.isDigit(c)) {                                     
                hasDigit = true;
            } else if (Character.isUpperCase(c)) {                         
                hasUpper = true;
            } else if (specialChars.indexOf(c) >= 0) {                    
                hasSpecial = true;
            }
        }

        if (hasDigit || hasUpper || hasSpecial) {                          
            return true;
        }
        return false;
    }
}