import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "quiz_attempt")
public class QuizAttempt implements Serializable {

    @Id
    @ManyToOne
    @JoinColumn(name = "learner_id")
    private Learner learner;

    @Id
    @ManyToOne
    @JoinColumn(name = "quiz_id")
    private Quiz quiz;

    @Column(name = "score", nullable = false, precision = 5, scale = 2)
    private BigDecimal score;

    @Column(name = "attempt_date", nullable = false)
    private LocalDate attempt_date;

    public QuizAttempt() {}

    public Learner getLearner() { return learner; }
    public void setLearner(Learner learner) { this.learner = learner; }

    public Quiz getQuiz() { return quiz; }
    public void setQuiz(Quiz quiz) { this.quiz = quiz; }

    public BigDecimal getScore() { return score; }
    public void setScore(BigDecimal score) { this.score = score; }

    public LocalDate getAttempt_date() { return attempt_date; }
    public void setAttempt_date(LocalDate attempt_date) { this.attempt_date = attempt_date; }
}
