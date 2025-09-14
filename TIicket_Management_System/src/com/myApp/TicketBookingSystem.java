package com.myApp;

import java.util.ArrayList;
import java.util.Iterator;
import com.myticket.Ticket;
import com.myuser.User;

public class TicketBookingSystem {

    private ArrayList<User> users = new ArrayList<User>();
    private ArrayList<Ticket> tickets = new ArrayList<Ticket>(); // global list

    // Create user
    public void createUser(User u) {
        if (getUserById(u.getUserId()) != null) {
            System.out.println("User with ID " + u.getUserId() + " already exists. Choose another ID.");
            return;
        }
        users.add(u);
        System.out.println("User created: " + u.getName() + " (ID: " + u.getUserId() + ")");
    }

    // Show all users
    public void showUsers() {
        if (users.isEmpty()) {
            System.out.println("No users found.");
            return;
        }
        for (User u : users) {
            u.displayUser();
        }
    }

    // Find a user by id
    public User getUserById(int userId) {
        for (User u : users) {
            if (u.getUserId() == userId) {
                return u;
            }
        }
        return null;
    }

    // Book ticket by passing userId and Ticket object
    public void bookTicket(int userId, Ticket t) {
        User u = getUserById(userId);
        if (u == null) {
            System.out.println("Invalid User ID. Create user before booking.");
            return;
        }
        t.setBookedUserId(userId);
        u.addTicket(t);
        tickets.add(t);
        System.out.println("Ticket booked successfully for user " + u.getName() + ". Ticket ID: " + t.getTicketId());
    }

    // Show journey by ticket id
    public void showJourneyByTicketId(int ticketId) {
        Ticket t = getTicketById(ticketId);
        if (t == null) {
            System.out.println("No ticket found with ID: " + ticketId);
            return;
        }
        User u = getUserById(t.getBookedUserId());
        if (u != null) {
            System.out.println("---- USER ----");
            u.displayUser();
        }
        System.out.println("---- TICKET ----");
        t.display();
    }

    // Get ticket from global list by ticketId
    public Ticket getTicketById(int ticketId) {
        for (Ticket t : tickets) {
            if (t.getTicketId() == ticketId) {
                return t;
            }
        }
        return null;
    }

    // Search tickets by userId
    public void searchTicketsByUserId(int userId) {
        User u = getUserById(userId);
        if (u == null) {
            System.out.println("No user found with ID: " + userId);
            return;
        }
        System.out.println("Tickets for user: " + u.getName());
        for (Ticket t : u.getTickets()) {
            t.display();
        }
    }

    // Change boarding point
    public void changeBoardingPoint(int userId, int ticketId, String newBoardingPoint) {
        User u = getUserById(userId);
        if (u == null) {
            System.out.println("No user found with ID: " + userId);
            return;
        }
        Ticket t = u.getTicketById(ticketId);
        if (t == null) {
            System.out.println("No ticket with ID " + ticketId + " found for user " + u.getName());
            return;
        }
        t.setBoardingPoint(newBoardingPoint);
        System.out.println("Boarding point updated for ticket " + ticketId);
    }

    // Cancel ticket
    public void cancelTicket(int userId, int ticketId) {
        User u = getUserById(userId);
        if (u == null) {
            System.out.println("No user found with ID: " + userId);
            return;
        }
        boolean removed = u.removeTicketById(ticketId);
        if (!removed) {
            System.out.println("User does not have ticket with ID: " + ticketId);
            return;
        }
        tickets.removeIf(t -> t.getTicketId() == ticketId);
        System.out.println("Ticket " + ticketId + " cancelled successfully.");
    }

    // Delete user
    public void deleteAccount(int userId) {
        Iterator<User> it = users.iterator();
        while (it.hasNext()) {
            User u = it.next();
            if (u.getUserId() == userId) {
                tickets.removeIf(t -> t.getBookedUserId() == userId);
                it.remove();
                System.out.println("User " + u.getName() + " deleted.");
                return;
            }
        }
        System.out.println("No user found with ID: " + userId);
    }
}
