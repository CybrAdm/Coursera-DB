import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "enrollment")
public class Enrollment implements Serializable {

    @Id
    @ManyToOne
    @JoinColumn(name = "learner_id")
    private Learner learner;

    @Id
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @Column(name = "enroll_date", nullable = false)
    private LocalDate enroll_date;

    @Column(name = "progress", precision = 5, scale = 2)
    private BigDecimal progress;

    @Column(name = "status", length = 50)
    private String status;

    @Column(name = "grade", precision = 5, scale = 2)
    private BigDecimal grade;

    public Enrollment() {}

    public Learner getLearner() { return learner; }
    public void setLearner(Learner learner) { this.learner = learner; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public LocalDate getEnroll_date() { return enroll_date; }
    public void setEnroll_date(LocalDate enroll_date) { this.enroll_date = enroll_date; }

    public BigDecimal getProgress() { return progress; }
    public void setProgress(BigDecimal progress) { this.progress = progress; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public BigDecimal getGrade() { return grade; }
    public void setGrade(BigDecimal grade) { this.grade = grade; }
}
