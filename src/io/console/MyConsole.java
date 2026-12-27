package io.console;

import java.io.Console;

public class MyConsole {

    static void main(String[] args) {

        Console c = System.console();

        System.out.println("Enter your name: ");
        String name = c.readLine();

        System.out.println("Welcome, " + name);
        System.out.println("Enter your password: ");

        char[] pass = c.readPassword();

        String password = String.valueOf(pass);
        System.out.println("Your password is: " + password);
    }
}
