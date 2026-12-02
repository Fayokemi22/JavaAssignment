
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentGradeTest {

    @Test
    void testSetNumberOfStudentWithSubject() {
        StudentGrade student = new StudentGrade();

        student.setNumberOfStudentWithSubject(2, 3);

         student.setStudentName(0, "John");
        student.setGrade(0, 0, 80);

        assertEquals("John", student.getStudentName(0));
        assertEquals(80, student.getGrade(0, 0));
    }

    @Test
    void testSetGrade() {
        StudentGrade student = new StudentGrade();

        student.setNumberOfStudentWithSubject(2, 3);

        student.setGrade(0, 1, 85);

        assertEquals(85, student.getGrade(0, 1));
    }

    @Test
    void testGetGrade() {
        StudentGrade student = new StudentGrade();

        student.setNumberOfStudentWithSubject(2, 3);

        student.setGrade(1, 2, 90);

        assertEquals(90, student.getGrade(1, 2));
    }

    @Test
    void testSetStudentName() {
        StudentGrade student = new StudentGrade();

        student.setNumberOfStudentWithSubject(2, 3);

        student.setStudentName(0, "Fayokemi");

        assertEquals("Fayokemi", student.getStudentName(0));
    }

    @Test
    void testGetStudentName() {
        StudentGrade student = new StudentGrade();

        student.setNumberOfStudentWithSubject(2, 3);

        student.setStudentName(1, "John");

        assertEquals("John", student.getStudentName(1));
    }
}
