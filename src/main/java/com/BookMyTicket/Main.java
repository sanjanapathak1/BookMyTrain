package com.BookMyTicket;

import java.util.List;
import java.util.Scanner;

public class Main {
    private final Scanner sc = new Scanner(System.in);
    private final UserService userService = new UserService();
    private final BookingService bookingService = new BookingService();

    public static void main(String[] args) {
        Main app = new Main();
        app.start();
    }

    public void start() {
        while (true) {
            if (!userService.isLoggedIn()) {
                System.out.println("\n===== Book My Ticket =====");
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("Enter Choice: ");

                int choice = sc.nextInt();
                sc.nextLine(); // Consume newline

                switch (choice) {
                    case 1 -> Register();
                    case 2 -> {
                        Login();
                        if (userService.isLoggedIn()) {
                            showMenu();
                        }
                    }
                    case 3 -> {
                        System.out.println("Thank You!");
                        return;
                    }
                    default -> System.out.println("Invalid Choice");
                }
            } else {
                showMenu();
            }
        }
    }

    public void Register() {
        System.out.print("Full Name: ");
        String fullName = sc.nextLine();

        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        System.out.print("Contact Number: ");
        int contact = sc.nextInt();
        sc.nextLine(); // Consume newline

        userService.RegisterUser(fullName, username, password, contact);
    }

    public void Login() {
        System.out.print("Username: ");
        String username = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        userService.LoginUser(username, password);
    }

    public void logout() {
        userService.logout();
    }

    public void showMenu() {
        while (userService.isLoggedIn()) {
            System.out.println("\n----- User Menu -----");
            System.out.println("1. Search Trains");
            System.out.println("2. Book Ticket");
            System.out.println("3. View My Tickets");
            System.out.println("4. Cancel Tickets");
            System.out.println("5. View All Trains");
            System.out.println("6. Logout");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1 -> SearchTrains();
                case 2 -> BookTicket();
                case 3 -> viewMyTicket();
                case 4 -> cancelTicket();
                case 5 -> BookingService.listAllTrains();
                case 6 -> {
                    logout();
                    return;
                }
                default -> System.out.println("Invalid Choice");
            }
        }
    }

    public void SearchTrains() {
        System.out.print("Enter the source Station: ");
        String sourceStation = sc.nextLine();

        System.out.print("Enter the destination Station: ");
        String destinationStation = sc.nextLine();

        List<Train> trains = BookingService.searchTrain(sourceStation, destinationStation);

        if (trains.isEmpty()) {
            System.out.println("There are no trains for that route");
            return;
        }

        System.out.println("Trains found:");
        for (Train train : trains) {
            System.out.println(train);
        }

        System.out.print("Do you want to Book ticket? (Yes/No): ");
        String bookTicket = sc.nextLine();

        if (bookTicket.equalsIgnoreCase("Yes")) {
            System.out.print("Enter Train ID: ");
            int trainID = sc.nextInt();

            System.out.print("Enter number of seats to book: ");
            int seats = sc.nextInt();
            sc.nextLine(); // Consume newline

            Ticket ticket = BookingService.Bookticket(
                    userService.getCurrentUser(),
                    trainID,
                    seats
            );

            if (ticket != null) {
                System.out.println("Booking Successful");
                System.out.println(ticket);
            }
        } else {
            System.out.println("Returning to Main Menu");
        }
    }

    private void BookTicket() {
        System.out.print("Enter the source Station: ");
        String sourceStation = sc.nextLine();

        System.out.print("Enter the destination Station: ");
        String destinationStation = sc.nextLine();

        List<Train> trains = BookingService.searchTrain(sourceStation, destinationStation);

        if (trains.isEmpty()) {
            System.out.println("There are no trains for that route");
            return;
        }

        System.out.println("Available Trains:");
        for (Train train : trains) {
            System.out.println(train);
        }

        System.out.print("Enter Train ID: ");
        int trainID = sc.nextInt();

        System.out.print("Enter number of seats to book: ");
        int seats = sc.nextInt();
        sc.nextLine(); // Consume newline

        Ticket ticket = BookingService.Bookticket(
                userService.getCurrentUser(),
                trainID,
                seats
        );

        if (ticket != null) {
            System.out.println("Booking Successful");
            System.out.println(ticket);
        }
    }

    private void viewMyTicket() {
        List<Ticket> ticketByUser = BookingService.getTicketList(userService.getCurrentUser());

        if (ticketByUser.isEmpty()) {
            System.out.println("No Tickets Booked Yet");
        } else {
            System.out.println("Your Tickets:");
            for (Ticket ticket : ticketByUser) {
                System.out.println(ticket);
            }
        }
    }

    private void cancelTicket() {
        System.out.print("Enter Ticket ID to cancel: ");
        int ticketID = sc.nextInt();
        sc.nextLine(); // Consume newline

        BookingService.cancelticket(ticketID, userService.getCurrentUser());
    }
}