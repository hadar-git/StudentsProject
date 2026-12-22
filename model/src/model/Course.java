package model;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.Objects;

public class Course implements Comparable<Course> {

    private long id;
    private String name;
    private DayOfWeek day;
    private LocalTime startTime;
    private LocalTime endTime;
    private int sumHours;
    private double price;

    public Course(long id, String name, DayOfWeek day, LocalTime startTime, LocalTime endTime, int sumHours, double price) {
        this.id = id;
        this.name = name;
        this.day = day;
        this.startTime = startTime;
        this.endTime = endTime;
        this.sumHours = sumHours;
        this.price = price;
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

    public DayOfWeek getDay() {
        return day;
    }

    public void setDay(DayOfWeek day) {
        this.day = day;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public int getSumHours() {
        return sumHours;
    }

    public void setSumHours(int sumHours) {
        this.sumHours = sumHours;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", day=" + day +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", sumHours=" + sumHours +
                ", price=" + price +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return id == course.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public int compareTo(Course o) {
        return id > o.id ? 1 : id == o.id ? 0 : -1;
    }

}
