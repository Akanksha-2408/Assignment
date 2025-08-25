package Task1;

import java.util.Scanner;

public class User {
    static Scanner sc = new Scanner(System.in);
    private String name;
    private String email;
    private String contact;

    public User() {
    }

    public User(String name, String email, String contact) {
        this.name = name;
        this.email = email;
        this.contact = contact;
    }

    //Getters and Setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User user)) return false;
        return email.equalsIgnoreCase(user.email); // uniquely identify user by email
    }

    @Override
    public int hashCode() {
        return email.toLowerCase().hashCode();
    }

}
