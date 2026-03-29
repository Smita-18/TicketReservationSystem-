/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vit.devops.macse639.ticketreservationsystem;

/**
 *
 * @author prana
 */
public class Ticket {
    private int ticketNo;
    private String start;
    private String dest;
    private int passengerNo;

    public Ticket(int ticketNo, String start, String dest, int passengerNo) {
        this.ticketNo = ticketNo;
        this.start = start;
        this.dest = dest;
        this.passengerNo = passengerNo;
    }

    public double paymentAmount() {
        System.out.println("Calculating ticket price...");
        return 500;
    }

    public int getTicketNo() {
        return ticketNo;
    }
}
