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

    @Id
    @ManyToOne
    @JoinColumn(name = "Block_id", nullable = false)
    private Block block;

    @Column(name = "Room_type", nullable = false, length = 20)
    private String roomType;

    @Column(name = "Status", nullable = false, length = 20)
    private String status;

    public Room() {
    }

    public Room(int roomNumber, String roomType, String status, Block block) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.status = status;
        this.block = block;
    }

    public static void insertRoom(
            EntityManagerFactory emf,
            int roomNumber,
            String roomType,
            String status,
            int blockId) {

        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            // Find the existing Block using its ID
            Block block = em.find(Block.class, blockId);

            if (block == null) {
                throw new Exception("Block with id " + blockId + " not found!");
            }

            // Create and fill the Room
            Room room = new Room();
            room.setRoomNumber(roomNumber);
            room.setRoomType(roomType);
            room.setStatus(status);
            room.setBlock(block);

            // Save the Room and commit the transaction
            em.persist(room);
            em.getTransaction().commit();

            System.out.println(
                    "Room inserted successfully: Room "
                    + roomNumber + " in Block " + blockId
            );

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            e.printStackTrace();

        } finally {
            em.close();
        }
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