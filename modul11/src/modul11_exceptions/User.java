package modul11_exceptions;

public class User {
    private String firstName;
    private String lastName;
    private String gender;
    private String address;
    private String username;
    private String password;

    private int failedLoginCount = 0;

    public User() {}

    public User(String firstName, String lastName, String gender, String address, String username, String password)
            throws InvalidPropertyException {

        setFirstName(firstName);
        setLastName(lastName);
        setGender(gender);
        setAddress(address);
        setUsername(username);
        setPassword(password);
    }

    public void setFirstName(String firstName) throws InvalidPropertyException {
        if (firstName.isEmpty())
            throw new InvalidPropertyException("First name cannot be empty!");
        this.firstName = firstName;
    }

    public void setLastName(String lastName) throws InvalidPropertyException {
        if (lastName.isEmpty())
            throw new InvalidPropertyException("Last name cannot be empty!");
        this.lastName = lastName;
    }

    public void setGender(String gender) throws InvalidPropertyException {
        if (!gender.equals("L") && !gender.equals("P"))
            throw new InvalidPropertyException("Gender must be L or P!");
        this.gender = gender;
    }

    public void setAddress(String address) throws InvalidPropertyException {
        if (address.isEmpty())
            throw new InvalidPropertyException("Address cannot be empty!");
        this.address = address;
    }

    public void setUsername(String username) throws InvalidPropertyException {
        if (username.isEmpty())
            throw new InvalidPropertyException("Username cannot be empty!");
        this.username = username;
    }

    public void setPassword(String password) throws InvalidPropertyException {
        if (password.length() < 5)
            throw new InvalidPropertyException("Password must be at least 5 characters!");
        this.password = password;
    }

    public void login(String username, String password)
            throws AuthenticationException, ExcessiveFailedLoginException {

        if (failedLoginCount >= 3)
            throw new ExcessiveFailedLoginException();

        if (!this.username.equals(username) || !this.password.equals(password)) {
            failedLoginCount++;
            throw new AuthenticationException("Incorrect username or password!");
        }

        System.out.println("Login successful!");
        failedLoginCount = 0;
    }
}
