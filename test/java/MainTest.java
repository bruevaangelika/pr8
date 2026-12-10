
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    private List<Student> createStudents() {
        List<Student> students = new ArrayList<>();

        students.add(new Student("Иванов Иван Иванович", 2, 4.5));
        students.add(new Student("Петров Петр Сергеевич", 3, 4.8));
        students.add(new Student("Сидорова Анна Павловна", 1, 4.9));
        students.add(new Student("Козлов Дмитрий Олегович", 2, 3.7));
        students.add(new Student("Смирнова Мария Андреевна", 3, 4.6));

        return students;
    }

    @Test
    void testFilterStudents() {
        List<Student> students = createStudents();

        List<Student> result = Main.filterStudents(
                students,
                student -> student.getGpa() > 4.5
        );

        assertEquals(3, result.size());

        for (Student student : result) {
            assertTrue(student.getGpa() > 4.5);
        }
    }

    @Test
    void testFilterStudentsEmpty() {
        List<Student> students = createStudents();

        List<Student> result = Main.filterStudents(
                students,
                student -> student.getGpa() > 5.0
        );

        assertTrue(result.isEmpty());
    }

    @Test
    void testSumGpa() {
        List<Student> students = createStudents();

        Calculation<Student> calculation =
                student -> student.getGpa();

        double result = Main.sum(students, calculation);

        assertEquals(22.5, result, 0.001);
    }

    @Test
    void testSumEmptyList() {
        List<Student> students = new ArrayList<>();

        Calculation<Student> calculation =
                student -> student.getGpa();

        double result = Main.sum(students, calculation);

        assertEquals(0.0, result, 0.001);
    }

    @Test
    void testSumFilteredStudents() {
        List<Student> students = createStudents();

        List<Student> filtered = Main.filterStudents(
                students,
                student -> student.getGpa() > 4.5
        );

        Calculation<Student> calculation =
                student -> student.getGpa();

        double result = Main.sum(filtered, calculation);

        assertEquals(14.3, result, 0.001);
    }

    @Test
    void testSortByGpaDescending() {
        List<Student> students = createStudents();

        Comparator<Student> comparator =
                (s1, s2) -> Double.compare(
                        s2.getGpa(), s1.getGpa()
                );

        students.sort(comparator);

        assertEquals(4.9, students.get(0).getGpa(), 0.001);
        assertEquals(4.8, students.get(1).getGpa(), 0.001);
        assertEquals(4.6, students.get(2).getGpa(), 0.001);
    }

    @Test
    void testCalculation() {
        Student student = new Student(
                "Иванов Иван Иванович", 2, 4.5
        );

        Calculation<Student> calculation =
                value -> value.getGpa();

        assertEquals(
                4.5,
                calculation.calculate(student),
                0.001
        );
    }
}
