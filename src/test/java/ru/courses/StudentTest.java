//package ru.courses;
//
//import org.junit.jupiter.api.*;
//import java.io.IOException;
//import java.util.List;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//class StudentTest {
//    private static GradeCheckStubServer stubServer;
//    private Student student;
//
//    @BeforeAll
//    static void startServer() throws IOException {
//        stubServer = new GradeCheckStubServer(5352);
//        stubServer.start();
//    }
//
//    @AfterAll
//    static void stopServer() {
//        stubServer.stop();
//    }
//
//    @BeforeEach
//    void setUp() {
//        student = new Student("Иван Петров");
//    }
//
//    @Test
//    void constructorAndNameMethodsShouldWork() {
//        assertEquals("Иван Петров", student.getName());
//        student.setName("Петр Иванов");
//        assertEquals("Петр Иванов", student.getName());
//    }
//
//    @Test
//    void getGradesShouldReturnCopy() {
//        student.addGrade(5);
//        student.addGrade(4);
//
//        List<Integer> grades = student.getGrades();
//        grades.add(3);
//        assertEquals(2, student.getGrades().size());
//        assertNotEquals(grades, student.getGrades());
//    }
//
//    @Test
//    void equalsAndHashCodeShouldWork() {
//        Student s1 = new Student("Анна");
//        s1.addGrade(5);
//
//        Student s2 = new Student("Анна");
//        s2.addGrade(5);
//
//        assertEquals(s1, s2);
//        assertEquals(s1.hashCode(), s2.hashCode());
//    }
//
//    @Test
//    void toStringShouldContainAllFields() {
//        student.addGrade(5);
//        student.addGrade(4);
//
//        String str = student.toString();
//        assertTrue(str.contains("Иван Петров"));
//        assertTrue(str.contains("5") && str.contains("4"));
//    }
//
//    @Test
//    void shouldAddValidGrades() {
//        student.addGrade(5);
//        student.addGrade(4);
//        student.addGrade(3);
//        student.addGrade(2);
//
//        assertEquals(4, student.getGrades().size());
//        assertTrue(student.getGrades().containsAll(List.of(2, 3, 4, 5)));
//    }
//
//    @Test
//    void shouldThrowExceptionForInvalidGrades() {
//        assertThrows(IllegalArgumentException.class, () -> student.addGrade(1));
//        assertThrows(IllegalArgumentException.class, () -> student.addGrade(6));
//        assertTrue(student.getGrades().isEmpty());
//    }
//
//    @Test
//    void shouldCalculateRating() {
//        student.addGrade(5);
//        student.addGrade(4);
//        student.addGrade(5);
//
//        int rating = student.raiting();
//        assertEquals(2, rating);
//    }
//}