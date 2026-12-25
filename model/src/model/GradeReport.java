package model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class GradeReport {

    private Student student;

    public GradeReport(Student student) {
        this.student = student;
    }

    public List<Integer> getAllGrades() {
        List<Integer> grades = new ArrayList<>();
        for (ArrayList<Integer> courseGrades : student.getCourses().values()) {
            grades.addAll(courseGrades);
        }
        return grades;
    }

    public int getHighestGrade() {
        return Collections.max(getAllGrades());
    }

    public int getLowestGrade() {
        return Collections.min(getAllGrades());
    }

    public int[] getSortedGrades() {
        List<Integer> grades = getAllGrades();
        int[] sorted = new int[grades.size()];
        for (int i = 0; i < sorted.length; i++) {
            sorted[i] = grades.get(i);
        }
        Arrays.sort(sorted);
        return sorted;
    }

    public double getAverage() {
        List<Integer> grades = getAllGrades();
        if (grades.isEmpty()) {
            return 0;
        }
        int sum = 0;
        for (Integer grade : grades) {
            sum += grade;
        }
        return (double) sum / grades.size();
    }

    public GradeLevel getLevel() {
        double average = getAverage();
        if (average >= 90) {
            return GradeLevel.EXCELLENT;
        }
        if (average >= 75) {
            return GradeLevel.GOOD;
        }
        if (average >= 60) {
            return GradeLevel.PASS;
        }
        return GradeLevel.FAIL;
    }

    public String buildReport() {
        StringBuilder report = new StringBuilder();
        report.append("Grades of ").append(student.getName().trim().toUpperCase()).append("\n");
        if (getAllGrades().isEmpty()) {
            report.append("No grades yet");
            return report.toString();
        }
        for (Course course : student.getCourses().keySet()) {
            report.append(course.getName()).append(": ").append(student.getCourses().get(course)).append("\n");
        }
        report.append("Highest: ").append(getHighestGrade()).append("\n");
        report.append("Lowest: ").append(getLowestGrade()).append("\n");
        report.append("Average: ").append(getAverage()).append("\n");
        report.append("Level: ").append(getLevel());
        return report.toString();
    }

}
