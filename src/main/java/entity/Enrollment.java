package entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "enrollment", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"learner_id", "course_id"})
})
public class Enrollment {

    // Surrogate key; one learner can enroll in the same course only once
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many-to-Many bridge: the learner side (ENROLLS_IN)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "learner_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Learner learner;

    // Many-to-Many bridge: the course side (ENROLLS_IN)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Course course;

    @Column(name = "enroll_date", nullable = false)
    private LocalDate enrollDate;

    // Relationship attributes: progress, status and grade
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

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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
        if (learner != null) learner.getEnrollments().add(enrollment);
        if (course != null) course.getEnrollments().add(enrollment);
        em.persist(enrollment);
        return enrollment;
    }
}
