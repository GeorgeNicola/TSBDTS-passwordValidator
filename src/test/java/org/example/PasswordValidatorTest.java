package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PasswordValidatorTest {

    // === Statement & Decision coverage ===

    @Test
    void T1_nullPassword_returnsFalse() {
        assertFalse(PasswordValidator.validate(null));
    }

    @Test
    void T2_validPassword_returnsTrue() {
        assertTrue(PasswordValidator.validate("Abc1!xyz"));
    }

    @Test
    void T3_onlyLowercase_returnsFalse() {
        assertFalse(PasswordValidator.validate("abcdefgh"));
    }

    // === Condition coverage (suplimentar) ===

    @Test
    void T4_shortPassword_returnsFalse() {
        assertFalse(PasswordValidator.validate("Abc"));
    }

    // === MC/DC coverage (suplimentar) ===

    @Test
    void T5_noUppercase_returnsFalse() {
        // c9=T (cifra), c10=F (fara majuscula), c11=T (special)
        assertFalse(PasswordValidator.validate("abc1!xyz"));
    }

    @Test
    void T6_noDigit_returnsFalse() {
        // c9=F (fara cifra), c10=T (majuscula), c11=T (special)
        assertFalse(PasswordValidator.validate("Abcd!xyz"));
    }

    @Test
    void T7_noSpecial_returnsFalse() {
        // c9=T (cifra), c10=T (majuscula), c11=F (fara special)
        assertFalse(PasswordValidator.validate("Abcd1xyz"));
    }
}