/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vit.devops.macse639.ticketreservationsystem;

/**
 *
 * @author prana
 */
public class TicketClerk {
    private String name;
    private String location;

    public TicketClerk(String name, String location) {
        this.name = name;
        this.location = location;
    }

    public void receivePayment(double amount) {
        System.out.println(name + " received Rs." + amount);
    }

    public void cancelTicket(Ticket t) {
        System.out.println("Clerk cancelled ticket: " + t.getTicketNo());
    }
}
