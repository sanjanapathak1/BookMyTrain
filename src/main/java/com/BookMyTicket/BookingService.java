package com.BookMyTicket;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class BookingService {
    private static List<Train> trainList = new ArrayList<>();
    private static List<Ticket> ticketList = new ArrayList<>();

    public BookingService() {
        trainList.add(new Train(101, "Rajdhani Express", "Delhi", "Mumbai", 100));
        trainList.add(new Train(102, "Shatabdi Express", "Delhi", "Chandigarh", 80));
        trainList.add(new Train(103, "Duronto Express", "Kolkata", "Delhi", 120));
        trainList.add(new Train(104, "Garib Rath", "Patna", "Delhi", 90));
        trainList.add(new Train(105, "Vande Bharat", "Varanasi", "New Delhi", 70));
        trainList.add(new Train(106, "Humsafar Express", "Lucknow", "Mumbai", 110));
        trainList.add(new Train(107, "Jan Shatabdi", "Jaipur", "Delhi", 85));
        trainList.add(new Train(108, "Sampark Kranti", "Bhopal", "Delhi", 95));
        trainList.add(new Train(109, "Tejas Express", "Mumbai", "Goa", 75));
        trainList.add(new Train(110, "Mahamana Express", "Varanasi", "Delhi", 100));
    }

    public static List<Train> searchTrain(String source, String destination) {
        List<Train> result = new ArrayList<>();
        for (Train train : trainList) {
            if (train.getSource().equalsIgnoreCase(source)
                    && train.getDestination().equalsIgnoreCase(destination)) {
                result.add(train);
            }
        }
        return result;
    }

    public static Ticket Bookticket(User user, int trainId, int seats) {
        for (Train train : trainList) {
            if (train.getTrainNo() == trainId) {
                if (train.bookTicket(seats)) {
                    Ticket ticket = new Ticket(user, train, seats);
                    ticketList.add(ticket);
                    return ticket;
                } else {
                    System.out.println("Not Enough Seats Available.");
                    return null;
                }
            }
        }
        System.out.println("Train ID not found.");
        return null;
    }

    public static List<Ticket> getTicketList(User user) {
        List<Ticket> userTickets = new ArrayList<>();
        for (Ticket ticket : ticketList) {
            if (ticket.getUser().getUsername().equalsIgnoreCase(user.getUsername())) {
                userTickets.add(ticket);
            }
        }
        return userTickets;
    }

    public static boolean cancelticket(int TicketId, User user) {
        Iterator<Ticket> iterator = ticketList.iterator();
        while (iterator.hasNext()) {
            Ticket ticket = iterator.next();
            if (ticket.getTicketId() == TicketId && ticket.getUser().getUsername().equalsIgnoreCase(user.getUsername())) {
                Train train = ticket.getTrain();
                train.cancelTicket(ticket.getSeat_booked());
                iterator.remove();
                System.out.println("Ticket has been cancelled.");
                return true;
            }
        }
        System.out.println("Ticket not found.");
        return false;
    }

    public static void listAllTrains() {
        for (Train train : trainList) {
            System.out.println(train);
        }
    }
}