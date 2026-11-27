package mn.edu.must.sqat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ScholarshipCalculatorTest {

    static final double EPS = 1e-9;
    ScholarshipCalculator calc;

    @BeforeEach
    void setUp() { calc = new ScholarshipCalculator(); }

    // ---- B1: сул assertion-уудыг ЯГ УТГЫН assertEquals болгосон ----

    @Test
    void letterGrade_exactValues() {
        assertEquals("A", calc.letterGrade(95));
        assertEquals("B", calc.letterGrade(85));
        assertEquals("C", calc.letterGrade(75));
        assertEquals("D", calc.letterGrade(65));
        assertEquals("F", calc.letterGrade(30));
    }

    @Test
    void letterGrade_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(-1));
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(101));
    }

    @Test
    void gpa_exactValues() {
        assertEquals(3.5, calc.gpa(new double[]{95, 85}), EPS);
        assertEquals(1.5, calc.gpa(new double[]{75, 65}), EPS);
        assertEquals(0.0, calc.gpa(new double[]{40}), EPS);
    }

    @Test
    void gpa_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(null));
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(new double[]{}));
    }

    @Test
    void scholarship_exactValues() {
        assertEquals(100, calc.scholarship(3.9, 16, false));
        assertEquals(70, calc.scholarship(3.5, 13, false));
        assertEquals(50, calc.scholarship(3.1, 5, false));
        assertEquals(0, calc.scholarship(2.0, 1, false));
        assertEquals(0, calc.scholarship(4.0, 20, true));
    }

    @Test
    void scholarship_invalidInputs_throw() {
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(4.1, 10, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(3.0, -1, false));
    }

    // ---- B2: зааг утгын тестүүд ----

    @Test
    void letterGrade_boundaries() {
        assertEquals("A", calc.letterGrade(100));
        assertEquals("A", calc.letterGrade(90));
        assertEquals("B", calc.letterGrade(89.99));
        assertEquals("B", calc.letterGrade(80));
        assertEquals("C", calc.letterGrade(79.99));
        assertEquals("C", calc.letterGrade(70));
        assertEquals("D", calc.letterGrade(69.99));
        assertEquals("D", calc.letterGrade(60));
        assertEquals("F", calc.letterGrade(59.99));
        assertEquals("F", calc.letterGrade(0));
    }

    @Test
    void letterGrade_justOutsideRange_throws() {
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(-0.01));
        assertThrows(IllegalArgumentException.class, () -> calc.letterGrade(100.01));
    }

    @Test
    void gpa_everyLetterAlone() {
        assertEquals(4.0, calc.gpa(new double[]{95}), EPS);
        assertEquals(3.0, calc.gpa(new double[]{85}), EPS);
        assertEquals(2.0, calc.gpa(new double[]{75}), EPS);
        assertEquals(1.0, calc.gpa(new double[]{65}), EPS);
        assertEquals(0.0, calc.gpa(new double[]{30}), EPS);
    }

    @Test
    void gpa_mixedAverage() {
        assertEquals(2.0, calc.gpa(new double[]{95, 85, 75, 65, 40}), EPS);
        assertEquals(2.625, calc.gpa(new double[]{95, 85, 75, 65, 40, 100, 90, 80}), EPS);
    }

    @Test
    void gpa_invalidScoreInArray_throws() {
        assertThrows(IllegalArgumentException.class, () -> calc.gpa(new double[]{90, 101}));
    }

    @Test
    void scholarship_gpa38_creditsBoundary() {
        assertEquals(100, calc.scholarship(3.8, 15, false));
        assertEquals(70, calc.scholarship(3.8, 14, false));
        assertEquals(70, calc.scholarship(3.79, 15, false));
        assertEquals(100, calc.scholarship(4.0, 15, false));
    }

    @Test
    void scholarship_gpa34_creditsBoundary() {
        assertEquals(70, calc.scholarship(3.4, 12, false));
        assertEquals(50, calc.scholarship(3.4, 11, false));
        assertEquals(50, calc.scholarship(3.39, 12, false));
    }

    @Test
    void scholarship_gpa30_boundary() {
        assertEquals(50, calc.scholarship(3.0, 0, false));
        assertEquals(0, calc.scholarship(2.99, 20, false));
    }

    @Test
    void scholarship_inputLimits() {
        assertEquals(0, calc.scholarship(0, 0, false));
        assertEquals(50, calc.scholarship(4, 0, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(-0.01, 10, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(4.01, 10, false));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(3.0, -1, false));
    }

    @Test
    void scholarship_violationWins_butValidationFirst() {
        assertEquals(0, calc.scholarship(3.9, 20, true));
        assertEquals(0, calc.scholarship(3.0, 0, true));
        assertThrows(IllegalArgumentException.class, () -> calc.scholarship(5, 10, true));
    }
}
