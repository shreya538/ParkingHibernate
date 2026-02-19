package in.kce.app;

import java.sql.Timestamp;
import java.util.Scanner;

import in.kce.dao.SlotDAO;
import in.kce.dao.TicketDAO;
import in.kce.entity.Slot;
import in.kce.entity.Ticket;

public class ParkingMain {

    public static void main(String[] args) {

        SlotDAO slotDAO = new SlotDAO();
        TicketDAO ticketDAO = new TicketDAO();
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Parking Lot Management Console ---");

        try {
            // --- Step 0: Ensure slot S001 exists ---
            String slotID = "S001";
            Slot slot = slotDAO.findSlot(slotID);
            if (slot == null) {
                slot = new Slot();
                slot.setSlotID(slotID);
                slot.setSlotType("CAR");
                slot.setCapacity(1);       // adjust capacity for test
                slot.setOccupiedCount(1);  // make it full to test "Parking Slot is Full"
                slot.setStatus("AVAILABLE");
                slotDAO.insertSlot(slot);
            }

            // --- Step 1: Park a vehicle ---
            String vehicleNumber = "KA01AB1234";
            Timestamp entryTime = new Timestamp(System.currentTimeMillis());

            slot = slotDAO.findSlot(slotID); // reload updated slot

            if (slot.getOccupiedCount() >= slot.getCapacity()) {
                System.out.println("Parking Slot is Full");
            } else {
                Ticket ticket = new Ticket();
                ticket.setTicketID(ticketDAO.generateTicketID());
                ticket.setSlotID(slotID);
                ticket.setVehicleNumber(vehicleNumber);
                ticket.setEntryTime(entryTime);
                ticket.setExitTime(null);
                ticket.setCharges(0.0);
                ticket.setStatus("ACTIVE");

                ticketDAO.recordTicket(ticket);
                slotDAO.updateOccupiedCount(slotID, slot.getOccupiedCount() + 1);

                System.out.println("PARKED");
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            // --- Step 2: Exit a vehicle ---
            int ticketID = 11001;
            Timestamp exitTime = new Timestamp(System.currentTimeMillis());

            // Ensure ticket exists before trying to close it
            Ticket ticket = ticketDAO.findTicket(ticketID);
            if (ticket == null) {
                // Insert ticket for exit test
                ticket = new Ticket();
                ticket.setTicketID(ticketID);
                ticket.setSlotID("S001");
                ticket.setVehicleNumber("KA01AB1234");
                ticket.setEntryTime(new Timestamp(System.currentTimeMillis()));
                ticket.setExitTime(null);
                ticket.setCharges(0.0);
                ticket.setStatus("ACTIVE");

                ticketDAO.recordTicket(ticket);
            }

            boolean closed = ticketDAO.closeTicket(ticketID, 50.0, exitTime);

            System.out.println(closed ? "EXITED" : "FAILED");

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}
