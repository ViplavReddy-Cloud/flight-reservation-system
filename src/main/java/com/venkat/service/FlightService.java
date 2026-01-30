package com.venkat.service;

import com.venkat.model.Flight;
import com.venkat.model.Reservation;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class FlightService {

    private final List<Flight> flights;
    private final Map<String, List<Reservation>> reservations = new HashMap<>();

    public FlightService(List<Flight> flights) {
        this.flights = new ArrayList<>(flights);
    }

    public List<Flight> searchFlights(String destination, LocalDateTime date) {
        LocalDate targetDate = date.toLocalDate();

        return flights.stream()
                .filter(f -> f.getDestination().equalsIgnoreCase(destination))
                .filter(f -> f.getDepartureTime().toLocalDate().equals(targetDate))
                .filter(f -> f.getAvailableSeats() > 0)
                .collect(Collectors.toList());
    }

    public synchronized Reservation bookFlight(
            String customerName, Flight flight, int seats) {

        if (flight.getAvailableSeats() < seats) {
            throw new IllegalStateException("Not enough seats available");
        }

        flight.reduceSeats(seats);
        Reservation reservation = new Reservation(customerName, flight, seats);

        reservations
                .computeIfAbsent(customerName.toLowerCase(), k -> new ArrayList<>())
                .add(reservation);

        return reservation;
    }

    public List<Reservation> getReservations(String customerName) {
        return reservations.getOrDefault(customerName.toLowerCase(), List.of());
    }
}
