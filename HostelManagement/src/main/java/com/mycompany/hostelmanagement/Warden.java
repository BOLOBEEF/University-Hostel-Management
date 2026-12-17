package com.mycompany.hostelmanagement;
import jakarta.persistence.*;
/**
 *
 * @author Gamal
 */

@Entity
@Table(name="wardens")
public class Warden {
    @Id
    @Column(name="warden_id")
    private int id;
    @Column(name="ssn" ,nullable=false,length=20,unique=true)
    private String ssn;
    @Column(name="first_name" ,nullable=false,length=20)
    private String first_name;
    @Column(name="middle_name" ,nullable=false,length=20)
    private String middle_name;
    @Column(name="last_name" ,nullable=false,length=20)
    private String last_name;
    @ManyToOne
    @JoinColumn(name="block_id")
    private Block block_id;
    
    public Warden(){}
    public Warden(int warden_id, String ssn, String first_name, String mid_name, String last_name, Block block_id) {
        this.id = warden_id;
        this.ssn = ssn;
        this.first_name = first_name;
        this.middle_name = mid_name;
        this.last_name = last_name;
        this.block_id = block_id;
    }
    public static void insertWarden(EntityManagerFactory emf, int wardenId, String ssn,
                                String firstName, String midName, String lastName, int blockId) {
    EntityManager em = emf.createEntityManager();
    try {
        em.getTransaction().begin();
        Block block = em.find(Block.class, blockId);
        if(block==null){
            throw new Exception("block with id "+ blockId +" not found!");
        }
        Warden warden = new Warden();
        warden.setId(wardenId);
        warden.setSsn(ssn);
        warden.setFirst_name(firstName);
        warden.setMid_name(midName);
        warden.setLast_name(lastName);
        warden.setBlock_id(block);
        em.persist(warden);
        em.getTransaction().commit();
        System.out.println("Warden inserted Successfully "+firstName+' '+lastName);
    }catch(Exception e){
        if(em.getTransaction().isActive()){
            em.getTransaction().rollback();
        }
        e.printStackTrace();
    }
    finally{
        em.close();
    }
    }
    
//    BONUS UPDATE AND DELETE REQUIREDFUNCTION
    
    public static void updateWarden(EntityManagerFactory emf, int wardenId, String ssn,
                                    String firstName, String midName, String lastName, int blockId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Warden warden = em.find(Warden.class, wardenId);
            if (warden == null) {
                throw new Exception("Warden with id " + wardenId + " not found!");
            }
            Block block = em.find(Block.class, blockId);
            if (block == null) {
                throw new Exception("Block with id " + blockId + " not found!");
            }
            warden.setSsn(ssn);
            warden.setFirst_name(firstName);
            warden.setMid_name(midName);
            warden.setLast_name(lastName);
            warden.setBlock_id(block);
            em.getTransaction().commit();
            System.out.println("Warden updated successfully: " + firstName + " " + lastName);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    public static void deleteWarden(EntityManagerFactory emf, int wardenId) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Warden warden = em.find(Warden.class, wardenId);
            if (warden == null) {
                throw new Exception("Warden with id " + wardenId + " not found!");
            }
            em.remove(warden);
            em.getTransaction().commit();
            System.out.println("Warden deleted successfully, id: " + wardenId);
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }
    
    public int getId() {
        return id;
    }
    public void setId(int warden_id) {
        this.id = warden_id;
    }
    public String getSsn() {
        return ssn;
    }
    public void setSsn(String ssn) {
        this.ssn = ssn;
    }
    public String getFirst_name() {
        return first_name;
    }
    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }
    public String getMid_name() {
        return middle_name;
    }
    public void setMid_name(String mid_name) {
        this.middle_name = mid_name;
    }
    public String getLast_name() {
        return last_name;
    }
    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }
    public Block getBlock_id() {
        return block_id;
    }
    public void setBlock_id(Block block_id) {
        this.block_id = block_id;
    }
    
}   
