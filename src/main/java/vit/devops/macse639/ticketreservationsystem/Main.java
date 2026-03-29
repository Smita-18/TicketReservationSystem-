/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package vit.devops.macse639.ticketreservationsystem;

/**
 *
 * @author prana
 */


public class Main {
    public static void main(String[] args) {

        Passenger p = new Passenger("Pranav", 21, "India");
        Ticket t = p.reserveSeat("Chennai", "Delhi");

        Train tr = new Train("Express", 101);
        tr.showTrain();

        double amount = t.paymentAmount();
        p.makePayment(amount);

        Payment pay = new Payment(amount);
        pay.processPayment();

        TicketClerk clerk = new TicketClerk("Smita", "Station A");
        clerk.receivePayment(amount);

        RailwayDatabase db = new RailwayDatabase(1);
        db.saveTicket(t);

        clerk.cancelTicket(t);
        db.deleteTicket(t);
    }
}
