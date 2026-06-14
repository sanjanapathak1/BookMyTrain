package com.BookMyTicket;

public class Ticket {
    public int TicketId;
    public User user;
    public Train train;
    public int seat_booked;
    public int PNR;
    private static int counter = 100;
    private static int pnrCounter = 450000;

    public Ticket(User user, Train train, int seat_booked) {
        this.TicketId = ++counter;
        this.user = user;
        this.train = train;
        this.seat_booked = seat_booked;
        this.PNR = ++pnrCounter;
    }

    public int getTicketId() {
        return TicketId;
    }

    public void setTicketId(int ticketId) {
        TicketId = ticketId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public int getSeat_booked() {
        return seat_booked;
    }

    public void setSeat_booked(int seat_booked) {
        this.seat_booked = seat_booked;
    }

    public int getPNR() {
        return PNR;
    }

    public void setPNR(int PNR) {
        this.PNR = PNR;
    }

    @Override
    public String toString() {
        return (user + " booked " + seat_booked + " Seats in " + train.TrainName + " | " + train.TrainNo + ". The PNR is " + PNR + " And The Ticket ID is " + TicketId);
    }
}