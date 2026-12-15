package entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "review")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "review_id")
    private Integer reviewId;

    @Column(name = "rating", nullable = false)
    @Check(constraints = "rating >= 1 AND rating <= 5")
    private Integer rating;

    @Column(name = "comment", length = 500)
    private String comment;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    // Many Reviews are written by One Learner (WRITES)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "learner_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Learner learner;

    // Many Reviews are about One Course (REVIEW_OF)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Course course;

    public Review() {}

    public Integer getReviewId() { return reviewId; }
    public void setReviewId(Integer reviewId) { this.reviewId = reviewId; }

    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Learner getLearner() { return learner; }
    public void setLearner(Learner learner) { this.learner = learner; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public static Review insertReview(EntityManager em, Integer rating, String comment, LocalDate date,
                                      Learner learner, Course course) {
        Review review = new Review();
        review.setRating(rating);
        review.setComment(comment);
        review.setDate(date);
        review.setLearner(learner);
        review.setCourse(course);
        if (learner != null) learner.getReviews().add(review);
        if (course != null) course.getReviews().add(review);
        em.persist(review);
        return review;
    }
}
