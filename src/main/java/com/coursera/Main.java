package com.coursera;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.flywaydb.core.Flyway;

public class Main {

    // Database connection settings (must match persistence.xml)
    private static final String DB_URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "1234";

    public static void main(String[] args) {
        // Step 1: Flyway runs V1 (tables) and V2 (view, function, procedure, index) once each
        Flyway flyway = Flyway.configure()
                .dataSource(DB_URL, DB_USER, DB_PASSWORD)
                .locations("classpath:db/migration")
                .load();
        flyway.migrate();
        System.out.println("Flyway migrations applied successfully!");

        // Step 2: open Hibernate using the "Coursera" persistence unit
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("Coursera");
        EntityManager em = emf.createEntityManager();

        try {
            // Step 3: insert the sample data inside one transaction
            em.getTransaction().begin();
            DataSeeder.seed(em);
            em.getTransaction().commit();
            System.out.println("All 20 tables seeded successfully!");
        } catch (Exception e) {
            // Undo everything if any insert fails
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
