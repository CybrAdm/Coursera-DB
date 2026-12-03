package entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "enrollment")
public class Enrollment implements Serializable {

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "learner_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Learner learner;

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Course course;

    @Column(name = "enroll_date", nullable = false)
    private LocalDate enrollDate;

    @Column(name = "progress", precision = 5, scale = 2)
    @Check(constraints = "progress >= 0 AND progress <= 100")
    private BigDecimal progress;

    @Column(name = "status", nullable = false, length = 50)
    @Check(constraints = "status IN ('Active', 'Completed', 'Dropped')")
    private String status;

    @Column(name = "grade", precision = 5, scale = 2)
    @Check(constraints = "grade >= 0 AND grade <= 100")
    private BigDecimal grade;

    public Enrollment() {}

    public Learner getLearner() { return learner; }
    public void setLearner(Learner learner) { this.learner = learner; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public LocalDate getEnrollDate() { return enrollDate; }
    public void setEnrollDate(LocalDate enrollDate) { this.enrollDate = enrollDate; }

    public BigDecimal getProgress() { return progress; }
    public void setProgress(BigDecimal progress) { this.progress = progress; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public BigDecimal getGrade() { return grade; }
    public void setGrade(BigDecimal grade) { this.grade = grade; }

    public static Enrollment insertEnrollment(EntityManager em, Learner learner, Course course, LocalDate enrollDate,
                                              BigDecimal progress, String status, BigDecimal grade) {
        Enrollment enrollment = new Enrollment();
        enrollment.setLearner(learner);
        enrollment.setCourse(course);
        enrollment.setEnrollDate(enrollDate);
        enrollment.setProgress(progress);
        enrollment.setStatus(status);
        enrollment.setGrade(grade);
        em.persist(enrollment);
        return enrollment;
    }
}
