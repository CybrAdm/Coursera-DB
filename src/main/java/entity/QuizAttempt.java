package entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "quiz_attempt", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"learner_id", "quiz_id"})
})
public class QuizAttempt {

    // Surrogate key; one attempt per learner per quiz
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many-to-Many bridge: the learner side (ATTEMPTS)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "learner_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Learner learner;

    // Many-to-Many bridge: the quiz side (ATTEMPTS)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "quiz_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Quiz quiz;

    // Relationship attributes: score and attempt date
    @Column(name = "score", nullable = false, precision = 5, scale = 2)
    @Check(constraints = "score >= 0 AND score <= 100")
    private BigDecimal score;

    @Column(name = "attempt_date", nullable = false)
    private LocalDate attemptDate;

    public QuizAttempt() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Learner getLearner() { return learner; }
    public void setLearner(Learner learner) { this.learner = learner; }

    public Quiz getQuiz() { return quiz; }
    public void setQuiz(Quiz quiz) { this.quiz = quiz; }

    public BigDecimal getScore() { return score; }
    public void setScore(BigDecimal score) { this.score = score; }

    public LocalDate getAttemptDate() { return attemptDate; }
    public void setAttemptDate(LocalDate attemptDate) { this.attemptDate = attemptDate; }

    public static QuizAttempt insertQuizAttempt(EntityManager em, Learner learner, Quiz quiz,
                                                BigDecimal score, LocalDate attemptDate) {
        QuizAttempt attempt = new QuizAttempt();
        attempt.setLearner(learner);
        attempt.setQuiz(quiz);
        attempt.setScore(score);
        attempt.setAttemptDate(attemptDate);
        if (learner != null) learner.getQuizAttempts().add(attempt);
        if (quiz != null) quiz.getAttempts().add(attempt);
        em.persist(attempt);
        return attempt;
    }
}
