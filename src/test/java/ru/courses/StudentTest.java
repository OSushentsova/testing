package ru.courses;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class StudentTest {

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student("Иван Петров");
    }

    @Test
    void getGradesShouldReturnUnmodifiableList() {

        student.addGrade(5);
        student.addGrade(4);

        List<Integer> grades = student.getGrades();

        assertEquals(2, grades.size());
        assertEquals(5, grades.get(0));
        assertEquals(4, grades.get(1));

        assertThrows(UnsupportedOperationException.class, () -> grades.add(3));
        assertThrows(UnsupportedOperationException.class, () -> grades.remove(0));
        assertThrows(UnsupportedOperationException.class, () -> grades.clear());
    }

    @Test
    void addGradeShouldModifyGradesList() {

        student.addGrade(5);
        student.addGrade(3);

        assertEquals(2, student.getGrades().size());
        assertTrue(student.getGrades().contains(5));
        assertTrue(student.getGrades().contains(3));
    }

    @Test
    void addGradeShouldThrowExceptionForInvalidGrades() {

        assertThrows(IllegalArgumentException.class, () -> student.addGrade(1));
        assertThrows(IllegalArgumentException.class, () -> student.addGrade(6));
        assertTrue(student.getGrades().isEmpty());
    }

    @Test
    void constructorAndNameMethodsShouldWork() {

        Student newStudent = new Student("Анна");
        assertEquals("Анна", newStudent.getName());

        newStudent.setName("Анна Петрова");
        assertEquals("Анна Петрова", newStudent.getName());
    }

    @Test
    void equalsAndHashCodeShouldWorkCorrectly() {
        Student student1 = new Student("Тест");
        student1.addGrade(5);
        student1.addGrade(4);

        Student student2 = new Student("Тест");
        student2.addGrade(5);
        student2.addGrade(4);

        Student student3 = new Student("Другой");

        assertEquals(student1, student2);
        assertNotEquals(student1, student3);
        assertNotEquals(student1, null);
        assertNotEquals(student1, new Object());
        assertEquals(student1, student1);

        assertEquals(student1.hashCode(), student2.hashCode());
    }

    @Test
    void toStringShouldReturnFormattedString() {
        student.addGrade(5);
        student.addGrade(4);

        String result = student.toString();

        assertTrue(result.contains("Иван Петров"));
        assertTrue(result.contains("5") && result.contains("4"));
    }
}