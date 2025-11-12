package test;

import main.SafetyController;
import org.testng.annotations.Test;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class CheckLineTester {
    @Test
    void testSafeLine() {
        String line = "1 2 3 2";
        assertTrue(SafetyController.checkLine(line));
    }

    @Test
    void testUnsafeLineCase_1() {
        String line = "1 3 2";
        assertFalse(SafetyController.checkLine(line));
    }

    @Test
    void testUnsafeLineCase_2() {
        String line = "1 5 4";
        assertFalse(SafetyController.checkLine(line));
    }
}
