package com.venkat.model;

public class Reservation {

    private final String customerName;
    private final Flight flight;
    private final int seatsBooked;

    public Reservation(String customerName, Flight flight, int seatsBooked) {
        if (seatsBooked <= 0) {
            throw new IllegalArgumentException("Seats must be greater than zero");
        }
        this.customerName = customerName;
        this.flight = flight;
        this.seatsBooked = seatsBooked;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Flight getFlight() {
        return flight;
    }

    public int getSeatsBooked() {
        return seatsBooked;
    }

    @Override
    public String toString() {
        return "Customer: " + customerName +
                ", Flight: " + flight.getFlightNumber() +
                ", Seats: " + seatsBooked;
    }
}
