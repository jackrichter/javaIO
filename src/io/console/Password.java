package io.console;

import java.io.Console;
import java.util.Arrays;

/// # ***Demo changing password securely using class Console***
public class Password {

    static void main(String[] args) {

        Console console = System.console();
        if (console == null) {
            System.err.println("No console available");
            System.exit(1);
        }

        String login = console.readLine("Login: ");
        char[] oldPassword = console.readPassword("Enter your old Password: ");

        if (verify(login, oldPassword)) {
            boolean noMatch;

            do {
                char[] newPassword1 = console.readPassword("Enter your new password: ");
                char[] newPassword2 = console.readPassword("Enter new password again: ");
                noMatch = !java.util.Arrays.equals(newPassword1, newPassword2);
                if (noMatch) {
                    console.format("Passwords don't match. Try again.%n");
                } else {
                    change(login, newPassword1);
                    console.format("Password for %s changed successfully.%n", login);
                }
                Arrays.fill(newPassword1, ' ');
                Arrays.fill(newPassword2, ' ');
            } while (noMatch);
        }
        Arrays.fill(oldPassword, ' ');
    }

    /// ***Dummy verify method***
    static boolean verify(String login, char[] password) {
        // Verify logic here according to rules
        return true;
    }

    /// ***Dummy change method***
    private static void change(String login, char[] newPassword1) {
        // Change password logic here according to rules
    }
}