package test;

import main.SafetyController;
import org.testng.annotations.Test;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class CheckLineTester {
    @Test
    void testSafeLineCase_1() {
        String line = "1 2 3 2";
        assertTrue(SafetyController.checkLine(line));
    }

    void testSafeLineCase_2() {
        String line = "1 3 2 4 5";
        assertTrue(SafetyController.checkLine(line));
    }

    @Test
    void testUnsafeLineCase_1() {
        String line = "1 3 2 2 2";
        assertFalse(SafetyController.checkLine(line));
    }

    @Test
    void testUnsafeLineCase_2() {
        String line = "1 5 3 4 2";
        assertFalse(SafetyController.checkLine(line));
    }
}
