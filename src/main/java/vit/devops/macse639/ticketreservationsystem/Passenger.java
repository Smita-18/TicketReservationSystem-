/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vit.devops.macse639.ticketreservationsystem;

/**
 *
 * @author prana
 */
public class Passenger {
    private String name;
    private int age;
    private String address;

    public Passenger(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public Ticket reserveSeat(String start, String dest) {
        System.out.println(name + " reserved seat from " + start + " to " + dest);
        return new Ticket(101, start, dest, 1);
    }

    public void makePayment(double amount) {
        System.out.println(name + " paid Rs." + amount);
    }

    public void cancelTicket() {
        System.out.println("Ticket cancelled by " + name);
    }
}
