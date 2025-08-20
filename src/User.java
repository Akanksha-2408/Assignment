public class User {
    private String name;
    private String email;
    private String contact;

    public User(String name, String email, String contact) {
        this.name = name;
        this.email = email;
        this.contact = contact;
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getContact() { return contact; }

    @Override
    public String toString() {
        return "Name: " + name + ", Email: " + email + ", Contact: " + contact;
    }
}
