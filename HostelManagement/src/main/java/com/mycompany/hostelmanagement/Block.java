/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.hostelmanagement;
/**
 *
 * @author manie3
 */
import jakarta.persistence.*;


@Entity
@Table(name = "blocks")
public class Block {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "block_id")
    private Integer blockId;

    @Column(name = "block_name", nullable = false, length = 50)
    private String blockName;

    @Column(name = "total_floors")
    private Integer totalFloors;

    public Block() {
    }

    public Block(String blockName, Integer totalFloors) {
        this.blockName = blockName;
        this.totalFloors = totalFloors;
    }

    public static void insertBlock(EntityManagerFactory emf, String blockName, Integer totalFloors) {
    EntityManager em = emf.createEntityManager();
    try {
        em.getTransaction().begin();
        Block block = new Block(blockName, totalFloors);
        em.persist(block);
        em.getTransaction().commit();
        System.out.println("Block inserted successfully: " + blockName);
    } catch (Exception e) {
        if (em.getTransaction().isActive()) {
            em.getTransaction().rollback();
        }
        e.printStackTrace();
    } finally {
        em.close();
    }
}

    public Integer getBlockId() { return blockId; }
    public void setBlockId(Integer blockId) { this.blockId = blockId; }

    public String getBlockName() { return blockName; }
    public void setBlockName(String blockName) { this.blockName = blockName; }

    public Integer getTotalFloors() { return totalFloors; }
    public void setTotalFloors(Integer totalFloors) { this.totalFloors = totalFloors; }
}