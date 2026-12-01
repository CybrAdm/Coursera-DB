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
    private int reviewId;

    @Column(name = "rating", nullable = false)
    @Check(constraints = "rating >= 1 AND rating <= 5")
    private int rating;

    @Column(name = "comment", length = 500)
    private String comment;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "learner_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Learner learner;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Course course;

    public Review() {}

    public int getReviewId() { return reviewId; }
    public void setReviewId(int reviewId) { this.reviewId = reviewId; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public Learner getLearner() { return learner; }
    public void setLearner(Learner learner) { this.learner = learner; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public static void insertReview(EntityManager em, int rating, String comment, LocalDate date,
                                    Learner learner, Course course) {
        Review review = new Review();
        review.setRating(rating);
        review.setComment(comment);
        review.setDate(date);
        review.setLearner(learner);
        review.setCourse(course);
        em.persist(review);
    }
}
