package io.scanner;

import java.io.File;
import java.io.FileInputStream;
import java.util.Scanner;

public class Scan {

    static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
//        Scanner scanner2 = new Scanner(new FileInputStream(new File("/samePath/file.txt")));

        System.out.println("Enter username: ");
        String username = scanner.nextLine();
        System.out.println("Username is: " + username);

        System.out.println("Enter age and salary: ");
        int age = scanner.nextInt();
        double salary = scanner.nextDouble();

        System.out.println("Age is: " + age);
        System.out.println("Salary is: " + salary);

        scanner.close();
    }
}
