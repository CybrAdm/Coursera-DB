package com.coursera;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.flywaydb.core.Flyway;

public class Main {

    private static final String DB_URL = "jdbc:postgresql://localhost:5432/postgres";
    private static final String DB_USER = "postgres";
    private static final String DB_PASSWORD = "1234";

    public static void main(String[] args) {
        Flyway flyway = Flyway.configure()
                .dataSource(DB_URL, DB_USER, DB_PASSWORD)
                .locations("classpath:db/migration")
                .load();
        flyway.migrate();
        System.out.println("Flyway migrations applied successfully!");

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("Coursera");
        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();
            DataSeeder.seed(em);
            em.getTransaction().commit();
            System.out.println("All 20 tables seeded successfully!");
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
