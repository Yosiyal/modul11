package modul11_exceptions;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            User u = new User("John", "Doe", "L", "Jl. Merpati No. 1", "admin", "admin");

            System.out.print("Masukkan username: ");
            String username = input.nextLine();
            System.out.print("Masukkan password: ");
            String password = input.nextLine();

            u.login(username, password);

        } catch (InvalidPropertyException e) {
            System.out.println("InvalidPropertyException: " + e.getMessage());
        } catch (ExcessiveFailedLoginException e) {
            System.out.println("ExcessiveFailedLoginException: " + e.getMessage());
        } catch (AuthenticationException e) {
            System.out.println("AuthenticationException: " + e.getMessage());
        }

        input.close();
    }
}
