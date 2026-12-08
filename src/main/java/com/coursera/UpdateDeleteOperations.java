package com.coursera;

import entity.Coupon;
import entity.Course;
import entity.Enrollment;
import entity.Learner;
import entity.Payment;
import entity.Review;
import entity.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.math.BigDecimal;

public class UpdateDeleteOperations {

    // ======================= UPDATE OPERATIONS =======================

    /** Update the price of an existing course. */
    public static Course updateCoursePrice(EntityManager em, Integer courseId, BigDecimal newPrice) {
        Course course = em.find(Course.class, courseId);
        if (course == null) {
            throw new IllegalArgumentException("Course " + courseId + " not found.");
        }
        System.out.println("Course '" + course.getTitle() + "' price: " + course.getPrice() + " -> " + newPrice);
        course.setPrice(newPrice);
        return em.merge(course);
    }

    /** Update a user's email. */
    public static User updateUserEmail(EntityManager em, Integer userId, String newEmail) {
        User user = em.find(User.class, userId);
        if (user == null) {
            throw new IllegalArgumentException("User " + userId + " not found.");
        }
        System.out.println("User " + userId + " email: " + user.getEmail() + " -> " + newEmail);
        user.setEmail(newEmail);
        return em.merge(user);
    }

    /** Update the progress (and grade) of a learner's enrollment in a course. */
    public static Enrollment updateEnrollmentProgress(EntityManager em, Integer learnerId, Integer courseId,
                                                      BigDecimal newProgress, BigDecimal newGrade) {
        Learner learner = em.find(Learner.class, learnerId);
        if (learner == null) {
            throw new IllegalArgumentException("Learner " + learnerId + " not found.");
        }

        // Look through the learner's enrollments for the requested course
        Enrollment enrollment = null;
        for (Enrollment e : learner.getEnrollments()) {
            if (e.getCourse().getCourseId().equals(courseId)) {
                enrollment = e;
                break;
            }
        }
        if (enrollment == null) {
            throw new IllegalArgumentException("Learner " + learnerId + " is not enrolled in course " + courseId + ".");
        }
        System.out.println("Enrollment (learner " + learnerId + ", course " + courseId + ") progress: "
                + enrollment.getProgress() + " -> " + newProgress);
        enrollment.setProgress(newProgress);
        enrollment.setStatus(newProgress.compareTo(new BigDecimal("100")) == 0 ? "Completed" : "Active");
        if (newGrade != null) {
            enrollment.setGrade(newGrade);
        }
        return em.merge(enrollment);
    }

    // ======================= DELETE OPERATIONS =======================

    /** Delete a review by its id. */
    public static boolean deleteReview(EntityManager em, Integer reviewId) {
        Review review = em.find(Review.class, reviewId);
        if (review == null) {
            System.out.println("Review " + reviewId + " not found; nothing deleted.");
            return false;
        }
        // Remove it from the parent lists so cascade does not save it again
        review.getLearner().getReviews().remove(review);
        review.getCourse().getReviews().remove(review);
        em.remove(review);
        System.out.println("Deleted review " + reviewId + ".");
        return true;
    }

    /** Delete a coupon by its id. Payments that used it keep their data with no coupon. */
    public static boolean deleteCoupon(EntityManager em, Integer couponId) {
        Coupon coupon = em.find(Coupon.class, couponId);
        if (coupon == null) {
            System.out.println("Coupon " + couponId + " not found; nothing deleted.");
            return false;
        }
        String code = coupon.getCode();
        for (Payment payment : coupon.getPayments()) {
            payment.setCoupon(null);
        }
        coupon.getPayments().clear();
        em.remove(coupon);
        System.out.println("Deleted coupon '" + code + "'.");
        return true;
    }

    // ======================= DEMO =======================

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("Coursera");
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            System.out.println("===== UPDATE =====");
            updateCoursePrice(em, 1, new BigDecimal("59.99"));
            updateUserEmail(em, 1, "adam.ahmed@cis.asu.edu.eg");
            updateEnrollmentProgress(em, 1, 2, new BigDecimal("100.00"), new BigDecimal("90.00"));

            System.out.println("===== DELETE =====");
            deleteReview(em, 2);
            deleteCoupon(em, 2); // coupon 2 = STUDENT50

            em.getTransaction().commit();
            System.out.println("Update and delete operations finished successfully!");
        } catch (RuntimeException e) {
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
