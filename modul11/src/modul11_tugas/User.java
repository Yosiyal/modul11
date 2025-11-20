package modul11_tugas;

public class User {
    private String firstName;
    private String lastName;
    private String gender;
    private String address;
    private String username;
    private String password;

    public User(String firstName, String lastName, String gender, String address, String username, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.address = address;
        this.username = username;
        this.password = password;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public String getFullName() {
        return firstName + " " + lastName;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}
