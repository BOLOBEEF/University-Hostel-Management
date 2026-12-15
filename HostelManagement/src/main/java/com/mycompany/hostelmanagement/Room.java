package com.mycompany.hostelmanagement;

import jakarta.persistence.*;
/**
 *
 * @author SHOKRY
 */
@Entity
@Table(name = "ROOM")
public class Room {

    @Id
    @Column(name = "Room_number")
    private int roomNumber;

    @Column(name = "Room_type", nullable = false, length = 20)
    private String roomType;

    @Column(name = "Status", nullable = false, length = 20)
    private String status;

    @ManyToOne
    @JoinColumn(name = "Block_id", nullable = false)
    private Block block;

    public Room() {
    }

    // Constructor
    public Room(int roomNumber, String roomType, String status, Block block) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.status = status;
        this.block = block;
    }

    
    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Block getBlock() {
        return block;
    }

    public void setBlock(Block block) {
        this.block = block;
    }
}