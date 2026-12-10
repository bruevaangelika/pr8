import java.io.*;
import java.util.*;
import java.nio.file.*;

import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;

public class Main {

    // Метод для фильтрации студентов
    public static List<Student> filterStudents(
            List<Student> students,
            Predicate<Student> predicate) {

        List<Student> result = new ArrayList<>();

        for (Student student : students) {
            if (predicate.test(student)) {
                result.add(student); //добавление в список
            }
        }

        return result;
    }

    // Метод для подсчета суммы
    public static <T> double sum(
            List<T> values,
            Calculation<T> calculation) {

        double result = 0; //переменная для накопления суммы

        for (T value : values) {
            result += calculation.calculate(value); //вычисление суммы
        }

        return result;
    }

    public static void main(String[] args) {

        // 1. Чтение данных из файла
        List<Student> students = new ArrayList<>();

        try {
            List<String> lines = Files.readAllLines(
                    Paths.get("students.txt"));

            int lineNumber = 0; //счетчик строк

            for (String line : lines) {
                lineNumber++;

                try {
                    String[] parts = line.split(";", -1);

                    if (parts.length != 3) { //проверка кол-ва полей
                        throw new IllegalArgumentException();
                    }

                    String fullName = parts[0].trim();
                    int course = Integer.parseInt(parts[1].trim());
                    double gpa = Double.parseDouble(parts[2].trim());
                    //проверка корректности данных
                    if (fullName.isEmpty() || course < 1
                            || !Double.isFinite(gpa)
                            || gpa < 0 || gpa > 5) {
                        throw new IllegalArgumentException();
                    }

                    students.add(new Student(fullName, course, gpa));

                } catch (Exception e) {
                    System.out.println(
                            "Пропущена ошибочная строка " + lineNumber
                                    + ": " + line);
                }
            }

        } catch (IOException e) {
            System.out.println("Ошибка чтения файла!");
            return;
        }

        System.out.println("Все студенты:");

        for (Student student : students) {
            System.out.println(student);
        }

        // 2. Группировка студентов по курсам
        Map<Integer, List<Student>> groups = new HashMap<>();

        for (Student student : students) {
            groups.computeIfAbsent(
                    student.getCourse(),
                    k -> new ArrayList<>()
            ).add(student);
        }

        System.out.println("\nГруппировка по курсам:");

        for (Map.Entry<Integer, List<Student>> entry : groups.entrySet()) {
            System.out.println("Курс " + entry.getKey() + ":");

            for (Student student : entry.getValue()) {
                System.out.println("  " + student.getFullName());
            }
        }

        // 3. Поиск уникальных фамилий
        Set<String> surnames = new HashSet<>();

        for (Student student : students) {
            surnames.add(student.getSurname());
        }

        System.out.println("\nУникальные фамилии:");
        System.out.println(surnames);

        System.out.println("Количество студентов: " + students.size());
        System.out.println("Количество уникальных фамилий: "
                + surnames.size());

        // 4. Топ-3 студентов по GPA
        Comparator<Student> comparator =
                (s1, s2) -> Double.compare(s2.getGpa(), s1.getGpa());
        //создание копии спсика
        List<Student> sortedStudents = new ArrayList<>(students);
        sortedStudents.sort(comparator);

        System.out.println("\nТоп-3 студентов по GPA:");

        for (int i = 0; i < Math.min(3, sortedStudents.size()); i++) {
            System.out.println(sortedStudents.get(i));
        }

        // 5. Predicate — отбор студентов по GPA
        Predicate<Student> predicate1 =
                student -> student.getGpa() > 4.5;

        Predicate<Student> predicate2 =
                student -> student.getGpa() > 5.0;

        List<Student> selectedStudents =
                filterStudents(students, predicate1);

        List<Student> emptyStudents =
                filterStudents(students, predicate2);

        System.out.println("\nСтуденты с GPA выше 4.5:");

        for (Student student : selectedStudents) {
            System.out.println(student);
        }

        System.out.println("\nСтуденты с GPA выше 5.0:");
        System.out.println(emptyStudents);

        // 6. Function и Consumer
        Function<Student, String> report =
                student -> student.getFullName()
                        + " — GPA: " + student.getGpa();

        Consumer<String> printer = System.out::println;

        System.out.println("\nОтчет по отобранным студентам:");

        for (Student student : selectedStudents) {
            String text = report.apply(student);
            printer.accept(text);
        }

        // 7. Calculation — вычисление суммы GPA
        Calculation<Student> calculation =
                student -> student.getGpa();

        double totalGpa = sum(students, calculation);
        double selectedGpa = sum(selectedStudents, calculation);
        double emptyGpa = sum(emptyStudents, calculation);

        System.out.println("\nСумма GPA всех студентов: " + totalGpa);
        System.out.println("Сумма GPA отобранных студентов: "
                + selectedGpa);
        System.out.println("Сумма GPA пустого списка: " + emptyGpa);
    }
}
