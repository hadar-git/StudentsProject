package model;

public class Main {

    public static void main(String[] args) {
        Credentials credentials = new Credentials("hadar", "1234");
        System.out.println(credentials);

        credentials.setUsername("hadar2");
        System.out.println(credentials.getUsername());
    }

}
