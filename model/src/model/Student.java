package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class Student {

    private long id;
    private String name;
    private String address;
    private Credentials credentials;
    private LocalDate birthDate;
    private HashMap<Course, ArrayList<Integer>> courses;

    public static class Builder {

    }

}
