package kz.ektu.dina.toleuzhanova.lab4.variant1;

import java.util.Arrays;

public class Student {
    private int id;
    private String name;
    private int age;
    private int[] grades;

    public Student(int id, String name, int age, int[] grades) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.grades = grades;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int[] getGrades() {
        return grades;
    }

    // средний балл: сумма оценок, делённая на их количество
    public double getAverageGrade() {
        if (grades == null || grades.length == 0) {
            return 0;
        }
        int sum = 0;
        for (int i = 0; i < grades.length; i++) {
            sum += grades[i];
        }
        return (double) sum / grades.length;
    }

    @Override
    public String toString() {
        return "Студент: id = " + id + ", имя = " + name + ", возраст = " + age
                + ", оценки = " + Arrays.toString(grades);
    }
}