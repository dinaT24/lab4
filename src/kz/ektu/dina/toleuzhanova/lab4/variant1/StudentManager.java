package kz.ektu.dina.toleuzhanova.lab4.variant1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class StudentManager {
    private static Student[] students;

    public static void main(String[] args) {
        students = new Student[3];
        students[0] = new Student(1, "Айгерим", 19, new int[]{85, 90, 78, 92, 88});
        students[1] = new Student(2, "Данияр", 20, new int[]{70, 65, 80, 75, 72});
        students[2] = new Student(3, "Алина", 18, new int[]{95, 98, 90, 93, 97});

        System.out.println("Список студентов:");
        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
            System.out.println("Средний балл: " + String.format("%.2f", students[i].getAverageGrade()));
        }

        System.out.println();
        System.out.println("Поиск студента по имени \"Данияр\":");
        printFoundStudent(findStudentByName("Данияр"));

        System.out.println("Поиск студента по имени \"Асель\":");
        printFoundStudent(findStudentByName("Асель"));

        System.out.println();
        double threshold = 80;
        System.out.println("Студенты со средним баллом выше " + threshold + ":");
        List<Student> goodStudents = getStudentsWithAverageAbove(threshold);
        for (Student s : goodStudents) {
            System.out.println(s.getName() + " - " + String.format("%.2f", s.getAverageGrade()));
        }

        System.out.println();
        sortStudentsByAverage();
        System.out.println("Студенты, отсортированные по среднему баллу (по убыванию):");
        for (int i = 0; i < students.length; i++) {
            System.out.println((i + 1) + ". " + students[i].getName() + " - "
                    + String.format("%.2f", students[i].getAverageGrade()));
        }
    }

    // возвращает студента с заданным именем или null, если такого нет
    public static Student findStudentByName(String name) {
        for (int i = 0; i < students.length; i++) {
            if (students[i].getName().equalsIgnoreCase(name)) {
                return students[i];
            }
        }
        return null;
    }

    // возвращает список студентов со средним баллом выше threshold
    public static List<Student> getStudentsWithAverageAbove(double threshold) {
        List<Student> result = new ArrayList<>();
        for (int i = 0; i < students.length; i++) {
            if (students[i].getAverageGrade() > threshold) {
                result.add(students[i]);
            }
        }
        return result;
    }

    // сортирует массив студентов по среднему баллу по убыванию
    public static void sortStudentsByAverage() {
        Arrays.sort(students, (a, b) -> Double.compare(b.getAverageGrade(), a.getAverageGrade()));
    }

    private static void printFoundStudent(Student student) {
        if (student == null) {
            System.out.println("Студент не найден");
        } else {
            System.out.println(student);
        }
    }
}
