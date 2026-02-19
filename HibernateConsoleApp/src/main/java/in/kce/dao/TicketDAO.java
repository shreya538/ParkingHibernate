package in.kce.dao;

import java.sql.Timestamp;

import org.hibernate.Session;
import org.hibernate.Transaction;

import in.kce.entity.Ticket;
import in.kce.util.HibernateUtil;

public class TicketDAO {

    public int generateTicketID() {
        return (int)(Math.random() * 100000);
    }

    // ✅ Record a new ticket
    public boolean recordTicket(Ticket ticket) throws Exception {
        Session con = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = con.beginTransaction();

        ticket.setExitTime(null);
        ticket.setCharges(0.0);
        ticket.setStatus("ACTIVE");

        con.save(ticket);

        tx.commit();
        con.close();

        return true;
    }

    // ✅ Close an existing ticket
    public boolean closeTicket(int ticketID, double charges, Timestamp exitTime) throws Exception {
        Session con = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = con.beginTransaction();

        Ticket ticket = con.get(Ticket.class, ticketID);

        if (ticket != null) {
            ticket.setExitTime(exitTime);
            ticket.setCharges(charges);
            ticket.setStatus("CLOSED");

            con.update(ticket);
            tx.commit();
            con.close();
            return true;
        }

        con.close();
        return false;
    }

    // ✅ Find ticket by ID (new method for checking before exit)
    public Ticket findTicket(int ticketID) throws Exception {
        Session con = HibernateUtil.getSessionFactory().openSession();
        Ticket ticket = con.get(Ticket.class, ticketID);
        con.close();
        return ticket;
    }
}
