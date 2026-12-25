package model;

import java.time.LocalDate;
import java.time.Period;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

public class Student implements Comparable<Student> {

    private long id;
    private String name;
    private String address;
    private Credentials credentials;
    private LocalDate birthDate;
    private HashMap<Course, ArrayList<Integer>> courses;

    public Student() {
        this.courses = new HashMap<>();
    }

    public Student(long id, String name, String address, Credentials credentials, LocalDate birthDate, HashMap<Course, ArrayList<Integer>> courses) {
        this.id = id;
        this.name = name;
        this.address = address;
        this.credentials = credentials;
        this.birthDate = birthDate;
        this.courses = courses;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Credentials getCredentials() {
        return credentials;
    }

    public void setCredentials(Credentials credentials) {
        this.credentials = credentials;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public HashMap<Course, ArrayList<Integer>> getCourses() {
        return courses;
    }

    public void setCourses(HashMap<Course, ArrayList<Integer>> courses) {
        this.courses = courses;
    }

    public int getAge() {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    public void addGrade(Course course, int grade) {
        if (!courses.containsKey(course)) {
            courses.put(course, new ArrayList<>());
        }
        courses.get(course).add(grade);
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", address='" + address + '\'' +
                ", credentials=" + credentials +
                ", birthDate=" + birthDate +
                ", courses=" + courses +
                '}';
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

    @Override
    public int compareTo(Student o) {
        return id>o.id? 1: id==o.id? 0 : -1;
    }

    public static class Builder {
        private long id;
        private String name;
        private String address;
        private Credentials credentials;
        private LocalDate birthDate;
        private HashMap<Course, ArrayList<Integer>> courses= new HashMap<>();


        public Builder id(long id) {
            this.id = id;
            return this;
        }

        public Builder name(String name) {
            this.name = name;
            return this;
        }


        public Builder address(String address) {
            this.address = address;
            return this;
        }



        public Builder credentials(Credentials credentials) {
            this.credentials = credentials;
            return this;
        }


        public Builder birthDate(LocalDate birthDate) {
            this.birthDate = birthDate;
            return this;
        }


        public Builder courses(HashMap<Course, ArrayList<Integer>> courses) {
            this.courses = courses;
            return this;
        }

        public Student build(){
            return new Student(id,name ,address , credentials, birthDate, courses);
        }
        

    }

}
