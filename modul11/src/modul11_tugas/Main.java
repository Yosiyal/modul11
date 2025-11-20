package modul11_tugas;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<User> listOfUser = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        initialize();

        while (true) {
            System.out.println("\nMenu Utama");
            System.out.println("1. Login");
            System.out.println("2. Sign Up");
            System.out.print("Pilihan : ");
            int pilih = input.nextInt();
            input.nextLine();

            if (pilih == 1) {
                handleLogin();
            } else if (pilih == 2) {
                handleSignUp();
            }
        }
    }

    // ===================================================
    // INITIALIZE USER DEFAULT
    // ===================================================
    public static void initialize() {
        User defaultUser = new User(
                "John",
                "Doe",
                "L",
                "Jl. Merpati No. 1 RT 1 RW 1, Banten",
                "admin",
                "admin"
        );
        listOfUser.add(defaultUser);
    }

    // ===================================================
    // LOGIN
    // ===================================================
    public static void handleLogin() {
        int attempts = 0;

        while (true) {
            System.out.println("\nMenu Login");
            System.out.println("1. Login");
            System.out.println("2. Sign Up");
            System.out.print("Pilihan : ");
            int menu = input.nextInt();
            input.nextLine();

            if (menu == 2) {
                handleSignUp();
                return;
            }

            System.out.print("Username : ");
            String username = input.nextLine();

            System.out.print("Password : ");
            String password = input.nextLine();

            boolean success = false;

            for (User u : listOfUser) {
                try {
                    if (u.login(username, password)) {
                        System.out.println("Selamat Datang! " + u.getFullName());
                        return;
                    } else {
                        throw new AuthenticationException("username / password salah");
                    }
                } catch (AuthenticationException e) {
                    System.out.println("Username : " + username + " / " + e.getMessage());
                    attempts++;
                }
            }

            // Jika sudah gagal 3 kali
            if (attempts >= 3) {
                try {
                    throw new ExcessiveFailedLoginException("Anda telah mencapai jumlah batas login");
                } catch (ExcessiveFailedLoginException e) {
                    System.out.println(e.getMessage());
                    return;
                }
            }
        }
    }

    // ===================================================
    // SIGN UP
    // ===================================================
    public static void handleSignUp() {

        System.out.print("Nama Depan : ");
        String firstName = input.nextLine();

        System.out.print("Nama Belakang : ");
        String lastName = input.nextLine();

        System.out.print("Jenis Kelamin (L/P) : ");
        String gender = input.nextLine();

        System.out.print("Alamat : ");
        String address = input.nextLine();

        String username;
        while (true) {
            System.out.print("Username : ");
            username = input.nextLine();

            if (username.length() <= 8) {
                System.out.println("Username harus lebih dari 8 karakter");
            } else {
                break;
            }
        }

        String password;
        while (true) {
            System.out.print("Password : ");
            password = input.nextLine();

            if (!isValidPassword(password)) {
                System.out.println("Password harus mengandung huruf besar, angka, minimum 6 karakter dan maksimum 16 karakter");
            } else {
                break;
            }
        }

        User newUser = new User(firstName, lastName, gender, address, username, password);
        listOfUser.add(newUser);

        System.out.println("User telah berhasil didaftarkan");
    }

    // ===================================================
    // VALIDASI PASSWORD
    // ===================================================
    public static boolean isValidPassword(String pw) {
        if (pw.length() < 6 || pw.length() > 16) return false;

        boolean hasUpper = false, hasDigit = false;

        for (char c : pw.toCharArray()) {
            if (Character.isUpperCase(c)) hasUpper = true;
            if (Character.isDigit(c)) hasDigit = true;
        }

        return hasUpper && hasDigit;
    }
}
