package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

public class Student {

    private long id;
    private String name;
    private String address;
    private Credentials credentials;
    private LocalDate birthDate;
    private HashMap<Course, ArrayList<Integer>> courses;

    public static class Builder {

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return id == student.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

}
