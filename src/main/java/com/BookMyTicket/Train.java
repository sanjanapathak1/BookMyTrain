package com.BookMyTicket;

public class Train {
    public int TrainNo;
    public String TrainName;
    public String Source;
    public String Destination;
    public int Total_Seats;
    public int Available_Seats;

    public Train(int trainNo, String trainName, String source, String destination, int total_Seats) {
        TrainNo = trainNo;
        TrainName = trainName;
        Source = source;
        Destination = destination;
        Total_Seats = total_Seats;
        Available_Seats = total_Seats;
    }

    public int getTrainNo() {
        return TrainNo;
    }

    public void setTrainNo(int trainNo) {
        TrainNo = trainNo;
    }

    public String getTrainName() {
        return TrainName;
    }

    public void setTrainName(String trainName) {
        TrainName = trainName;
    }

    public String getSource() {
        return Source;
    }

    public void setSource(String source) {
        Source = source;
    }

    public String getDestination() {
        return Destination;
    }

    public void setDestination(String destination) {
        Destination = destination;
    }

    public int getTotal_Seats() {
        return Total_Seats;
    }

    public void setTotal_Seats(int total_Seats) {
        Total_Seats = total_Seats;
    }

    public int getAvailable_Seats() {
        return Available_Seats;
    }

    public void setAvailable_Seats(int available_Seats) {
        Available_Seats = available_Seats;
    }

    public boolean bookTicket(int count) {
        if (count <= Available_Seats) {
            Available_Seats -= count;
            return true;
        } else {
            System.out.println("Seats Not Available In this Train.");
            return false;
        }
    }

    public void cancelTicket(int count) {
        Available_Seats += count;
        if (Available_Seats > Total_Seats) {
            Available_Seats = Total_Seats;
        }
    }

    @Override
    public String toString() {
        return (TrainName + " | ( " + TrainNo + ") |" + " from " + Source + " to " + Destination + " has " + Available_Seats + " seats available");
    }
}