package com.mycompany.hostelmanagement;

import jakarta.persistence.*;
/**
 *
 * @author SHOKRY
 */

@Entity
@Table(name = "rooms")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "room_number")
    private int roomNumber;

    @ManyToOne
    @JoinColumn(name = "block_id", nullable = false)
    private Block block;

    @Column(name = "room_type", nullable = false, length = 10)
    private String roomType;

    @Column(name = "status", length = 15)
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

           
            Block block = em.find(Block.class, blockId);

            if (block == null) {
                throw new Exception("Block with id " + blockId + " not found!");
            }

           
            Room room = new Room();
            room.setRoomNumber(roomNumber);
            room.setRoomType(roomType);
            room.setStatus(status);
            room.setBlock(block);

           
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