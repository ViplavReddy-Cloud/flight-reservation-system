package com.venkat;
import com.venkat.model.Flight;
import com.venkat.model.Reservation;
import com.venkat.service.FlightService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        FlightService service = new FlightService(seedFlights());
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Search Flights");
            System.out.println("2. Book Flight");
            System.out.println("3. View Reservations");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Destination: ");
                    String dest = scanner.nextLine();
                    System.out.print("Date (YYYY-MM-DD): ");
                    LocalDate date = LocalDate.parse(scanner.nextLine());

                    List<Flight> flights =
                            service.searchFlights(dest, date.atStartOfDay());

                    flights.forEach(System.out::println);
                }
                case 2 -> {
                    System.out.print("Customer Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Flight Number: ");
                    String flightNum = scanner.nextLine();

                    Flight flight = seedFlights().stream()
                            .filter(f -> f.getFlightNumber().equals(flightNum))
                            .findFirst()
                            .orElseThrow();

                    System.out.print("Seats: ");
                    int seats = scanner.nextInt();

                    Reservation r = service.bookFlight(name, flight, seats);
                    System.out.println("Booked: " + r);
                }
                case 3 -> {
                    System.out.print("Customer Name: ");
                    String name = scanner.nextLine();
                    service.getReservations(name).forEach(System.out::println);
                }
                case 4 -> System.exit(0);
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private static List<Flight> seedFlights() {
        return List.of(
                new Flight("AA101", "Dallas",
                        LocalDateTime.now().plusDays(1), 10),
                new Flight("UA202", "Chicago",
                        LocalDateTime.now().plusDays(2), 5)
        );
    }
}
