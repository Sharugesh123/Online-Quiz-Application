package com.quizapp;

import com.quizapp.model.User;
import com.quizapp.service.QuizService;
import com.quizapp.service.UserService;

import java.util.Scanner;

public class MainApp {
    private static UserService userService = new UserService();
    private static QuizService quizService = new QuizService();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        User currentUser = null;

        while (true) {
            System.out.println();
            System.out.println("=== Online Quiz App ===");
            System.out.println("1) Register");
            System.out.println("2) Login");
            System.out.println("3) Start Quiz (must be logged in)");
            System.out.println("4) Exit");
            System.out.print("Choose: ");
            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter username: ");
                    String ru = sc.nextLine().trim();
                    System.out.print("Enter password: ");
                    String rp = sc.nextLine().trim();
                    boolean regOk = userService.register(ru, rp);
                    System.out.println(regOk ? "Registered successfully." : "Registration failed (maybe username exists).");
                    break;
                case "2":
                    System.out.print("Username: ");
                    String lu = sc.nextLine().trim();
                    System.out.print("Password: ");
                    String lp = sc.nextLine().trim();
                    currentUser = userService.login(lu, lp);
                    System.out.println(currentUser != null ? "Login success." : "Login failed.");
                    break;
                case "3":
                    if (currentUser == null) {
                        System.out.println("Please login first.");
                    } else {
                        quizService.startQuiz(currentUser);
                    }
                    break;
                case "4":
                    System.out.println("Goodbye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
