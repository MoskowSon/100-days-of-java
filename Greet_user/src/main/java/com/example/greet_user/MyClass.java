package com.example.greet_user;

import java.util.Scanner;

public class MyClass {
    static  Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Please enter your name: ");
        String username = scanner.nextLine();
        System.out.println("Hello there, " + username);
    }
}