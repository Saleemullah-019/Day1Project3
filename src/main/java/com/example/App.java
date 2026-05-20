package com.example;

public class App {

    public static void main(String[] args) {

        User user1 = new User(1, "Saleem", "saleem@gmail.com");

        Ticket ticket1 = new Ticket(
                101,
                "Login Issue",
                "Unable to login",
                "Open",
                user1
        );

        // Print details
        System.out.println(user1);

        System.out.println();

        System.out.println(ticket1);
    }
}