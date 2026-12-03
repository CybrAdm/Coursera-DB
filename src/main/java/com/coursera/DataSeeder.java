package com.coursera;

import entity.*;
import entity.Module;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
import java.time.LocalDate;

public class DataSeeder {

    public static void seed(EntityManager em) {
        if (!em.getTransaction().isActive()) {
            throw new IllegalStateException("An active transaction is required to seed the database.");
        }
        Long existingUsers = em.createQuery("SELECT COUNT(u) FROM User u", Long.class).getSingleResult();
        if (existingUsers > 0) {
            System.out.println("Database already seeded; skipping duplicate insertion.");
            return;
        }

        // 1. Users (4 records)
        User u1 = User.insertUser(em, "Adam", "Ahmed", "20251701706@cis.asu.edu.eg");
        User u2 = User.insertUser(em, "Yousef", "Allam", "20251701751@cis.asu.edu.eg");
        User u3 = User.insertUser(em, "Radwa", "Moustafa", "radwa.moustafa@cis.asu.edu.eg");
        User u4 = User.insertUser(em, "Shamia", "Magdy", "shamia_magdy@cis.asu.edu.eg");

        // 2. Universities (2 records)
        University univ1 = University.insertUniversity(em, "Ain Shams University", "Egypt", "https://www.asu.edu.eg");
        University univ2 = University.insertUniversity(em, "Massachusetts Institute of Technology", "USA", "https://www.mit.edu");

        // 3. Categories (3 records)
        Category cat1 = Category.insertCategory(em, "Computer Science", null);
        Category cat2 = Category.insertCategory(em, "Artificial Intelligence", cat1);
        Category cat3 = Category.insertCategory(em, "Database Systems", cat1);

        // 4. Instructors (2 records)
        Instructor inst1 = Instructor.insertInstructor(em, u3, "Information Systems Professor", new BigDecimal("4.95"), univ1);
        Instructor inst2 = Instructor.insertInstructor(em, u4, "Information Systems Teaching Assistant", new BigDecimal("4.85"), univ2);

        // 5. Learners (2 records)
        Learner l1 = Learner.insertLearner(em, u1, "Egypt", LocalDate.of(2006, 6, 25));
        Learner l2 = Learner.insertLearner(em, u2, "Egypt", LocalDate.of(2006, 1, 6));

        // 6. Learner Phones (3 records)
        LearnerPhone.insertLearnerPhone(em, l1, "+201116622100");
        LearnerPhone.insertLearnerPhone(em, l1, "+201007784298");
        LearnerPhone.insertLearnerPhone(em, l2, "+201223456789");

        // 7. Courses (3 records)
        Course c1 = Course.insertCourse(em, "Introduction to Programming", "Beginner", new BigDecimal("49.99"), "English", univ1, cat1);
        Course c2 = Course.insertCourse(em, "Database Management Systems", "Intermediate", new BigDecimal("79.99"), "English", univ2, cat3);
        Course c3 = Course.insertCourse(em, "Machine Learning Specialization", "Advanced", new BigDecimal("99.99"), "English", univ1, cat2);

        // 8. Course Prerequisites (2 records)
        CoursePrerequisite.insertCoursePrerequisite(em, c2, c1);
        CoursePrerequisite.insertCoursePrerequisite(em, c3, c1);

        // 9. Course Instructors (3 records)
        CourseInstructor.insertCourseInstructor(em, c1, inst1, "Lead Instructor");
        CourseInstructor.insertCourseInstructor(em, c2, inst2, "Lead Instructor");
        CourseInstructor.insertCourseInstructor(em, c3, inst1, "Lead Instructor");

        // 10. Enrollments (3 records)
        Enrollment.insertEnrollment(em, l1, c1, LocalDate.of(2026, 10, 1), new BigDecimal("100.00"), "Completed", new BigDecimal("95.50"));
        Enrollment.insertEnrollment(em, l1, c2, LocalDate.of(2026, 11, 1), new BigDecimal("50.00"), "Active", null);
        Enrollment.insertEnrollment(em, l2, c2, LocalDate.of(2026, 11, 5), new BigDecimal("100.00"), "Completed", new BigDecimal("92.00"));

        // 11. Reviews (2 records)
        Review.insertReview(em, 5, "Clear explanations and practical exercises.", LocalDate.of(2026, 10, 20), l1, c1);
        Review.insertReview(em, 4, "Strong coverage of relational modeling and SQL.", LocalDate.of(2026, 11, 25), l2, c2);

        // 12. Certificates (2 records)
        Certificate.insertCertificate(em, LocalDate.of(2026, 10, 20), "CERT-CRS-1001", l1, c1);
        Certificate.insertCertificate(em, LocalDate.of(2026, 11, 25), "CERT-CRS-1002", l2, c2);

        // 13. Coupons (2 records)
        Coupon cp1 = Coupon.insertCoupon(em, "WELCOME20", new BigDecimal("20.00"), LocalDate.of(2027, 12, 31));
        Coupon cp2 = Coupon.insertCoupon(em, "STUDENT50", new BigDecimal("50.00"), LocalDate.of(2027, 6, 30));

        // 14. Payments (3 records)
        Payment.insertPayment(em, new BigDecimal("39.99"), "Credit Card", LocalDate.of(2026, 10, 1), "Completed", l1, c1, cp1);
        Payment.insertPayment(em, new BigDecimal("39.99"), "PayPal", LocalDate.of(2026, 11, 1), "Completed", l1, c2, cp2);
        Payment.insertPayment(em, new BigDecimal("79.99"), "Credit Card", LocalDate.of(2026, 11, 5), "Completed", l2, c2, null);

        // 15. Modules (3 records)
        Module m1 = Module.insertModule(em, c1, 1, "Programming Basics");
        Module m2 = Module.insertModule(em, c2, 1, "Relational Modeling and ERD");
        Module m3 = Module.insertModule(em, c2, 2, "SQL Views and Indexing");

        // 16. Lessons (3 records)
        Lesson les1 = Lesson.insertLesson(em, m1, 1, "Variables and Control Flow", "Video", 25);
        Lesson les2 = Lesson.insertLesson(em, m2, 1, "Entity-Relationship Diagrams", "Video", 35);
        Lesson.insertLesson(em, m3, 1, "PostgreSQL Views and Indexes", "Reading", 20);

        // 17. Lesson Completions (2 records)
        LessonCompletion.insertLessonCompletion(em, l1, les1, LocalDate.of(2026, 10, 5));
        LessonCompletion.insertLessonCompletion(em, l2, les2, LocalDate.of(2026, 11, 10));

        // 18. Quizzes (2 records)
        Quiz q1 = Quiz.insertQuiz(em, m1, "Module 1 Assessment", new BigDecimal("70.00"));
        Quiz q2 = Quiz.insertQuiz(em, m2, "ERD and Normalization Quiz", new BigDecimal("75.00"));

        // 19. Questions (2 records)
        Question.insertQuestion(em, q1, 1, "Which keyword declares a constant in Java?", "final");
        Question.insertQuestion(em, q2, 1, "What uniquely identifies a weak entity within its owner?", "Partial key");

        // 20. Quiz Attempts (2 records)
        QuizAttempt.insertQuizAttempt(em, l1, q1, new BigDecimal("95.00"), LocalDate.of(2026, 10, 10));
        QuizAttempt.insertQuizAttempt(em, l2, q2, new BigDecimal("88.50"), LocalDate.of(2026, 11, 15));
    }
}