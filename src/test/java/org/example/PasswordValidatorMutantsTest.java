package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PasswordValidatorMutantsTest {

    // original vs mutant echivalent - rezultatul trebuie sa fie la fel
    @Test
    void T1_nullPassword_returnsFalse() {
        boolean original = PasswordValidator.validate(null);
        boolean mutantEq = PasswordValidatorMutants.validateEquivalentMutant(null);
        assertEquals(original, mutantEq, "Original si mutantul echivalent trebuie sa dea acelasi rezultat");
    }

    //  compara original si mutant killed - rezultatul trebuie sa fie diferit
    @Test
    void T2_validPasswordLength_MutantReturnsFalse() {
        String pwd = "Abc1!xyz";
        boolean original = PasswordValidator.validate(pwd);
        boolean killedMutant = PasswordValidatorMutants.validateKilledMutant(pwd);
        assertNotEquals(original, killedMutant, "Testul trebuie sa omoare mutantul "
                + "omorat (rezultate diferite): original=" + original + ", killedMutant=" + killedMutant + ")");
    }


    // 3) T1 - original vs mutant omorat - rezultatul poate fi diferit (nu trebuie omorat mutantul)
    @Test
    void T1_nullPassword_returnFalse() {
        boolean original = PasswordValidator.validate(null);
        boolean survivingMutant = PasswordValidatorMutants.validateSurvivingMutant(null);
        assertEquals(original, survivingMutant, "Original si mutantul supravietuitor nu trebuie sa fie omorat de acest test");
    }

}