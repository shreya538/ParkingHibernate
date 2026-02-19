package in.kce.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "slot")
public class Slot {

    @Id
    @Column(name = "slot_id")
    private String slotID;

    @Column(name = "slot_type")
    private String slotType;

    @Column(name = "capacity")
    private int capacity;

    @Column(name = "occupied_count")
    private int occupiedCount;

    @Column(name = "status")
    private String status;

    // Getters and setters remain exactly the same
    public String getSlotID() {
        return slotID;
    }

    public void setSlotID(String slotID) {
        this.slotID = slotID;
    }

    public String getSlotType() {
        return slotType;
    }

    public void setSlotType(String slotType) {
        this.slotType = slotType;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getOccupiedCount() {
        return occupiedCount;
    }

    public void setOccupiedCount(int occupiedCount) {
        this.occupiedCount = occupiedCount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
