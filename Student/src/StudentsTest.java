import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentsTest {
     StudentsMethod studentsMethod;

    @BeforeEach
    void setUp() {
         studentsMethod = new StudentsMethod();
    }

    @Test
    void testThatStudentsCanBeCreated() {
        assertNotNull(studentsMethod);
    }
    @Test
    void testForIntroduce() {

        studentsMethod.setName("Fayokemi");
        studentsMethod.setGrade(3);

        String actual = studentsMethod.introduce();

        String expected = "Student name: Fayokemi\nStudent Grade : 3";

        assertEquals(expected, actual);
    }

    @Test
    void testThatStudentsCanBeIntroduced() {
        studentsMethod.setGrade(3);
        assertEquals(4, studentsMethod.getGrade() + 1);
    }
    @Test
    void testForPromote() {

        studentsMethod.setName("Fayokemi");
        studentsMethod.setGrade(3);
        assertEquals("Student Grade has been increased "+studentsMethod.getGrade()+1,  studentsMethod.promote());
    }
    @Test
    void testThatStudentHasPassed() {
        studentsMethod.setName("Fayokemi");
        studentsMethod.setGrade(4);
        assertTrue(studentsMethod.hasPassed(100));
    }
    @Test
    void testThatStudentWillGraduate() {
        studentsMethod.setName("Fayokemi");
        studentsMethod.setGrade(12);
        assertTrue(studentsMethod.isGraduating());
    }
}