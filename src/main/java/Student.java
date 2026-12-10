
public class Student {
    private String fullName;
    private int course;
    private double gpa;
    //конструктор
    public Student(String fullName, int course, double gpa) {
        this.fullName = fullName;
        this.course = course;
        this.gpa = gpa;
    }

    public String getFullName() {
        return fullName;
    }

    public int getCourse() {
        return course;
    }

    public double getGpa() {
        return gpa;
    }

    // Получение фамилии
    public String getSurname() {
        return fullName.split(" ")[0];
    }

    @Override
    public String toString() {
        return fullName + ", курс: " + course + ", GPA: " + gpa;
    }
}
