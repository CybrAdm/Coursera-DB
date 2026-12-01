package com.coursera;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Main {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("Coursera");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();
            DataSeeder.seed(em);
            em.getTransaction().commit();
            System.out.println("Schema synced and all 20 tables seeded successfully!");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw e;
        } finally {
            em.close();
            emf.close();
        }
    }
}
