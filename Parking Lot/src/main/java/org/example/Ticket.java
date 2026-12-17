package org.example;

import org.example.Vehicle.Vehicle;

import java.time.LocalDate;
import java.util.Date;

public class Ticket {
    int ticketId;
    Spot spot;
    Vehicle vehicle;
    LocalDate createdAt;

    Ticket(Spot spot, Vehicle vehicle, int ticketId) {
        this.createdAt = LocalDate.now();
        this.vehicle = vehicle;
        this.spot = spot;
        this.ticketId = ticketId;
    }
}
