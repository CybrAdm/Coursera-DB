import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "certificate")
public class Certificate {

    @Id
    @Column(name = "certificate_id")
    private int certificate_id;

    @Column(name = "issue_date", nullable = false)
    private LocalDate issue_date;

    @Column(name = "verification_code", nullable = false, unique = true, length = 100)
    private String verification_code;

    @ManyToOne
    @JoinColumn(name = "learner_id", nullable = false)
    private Learner learner;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    public Certificate() {}

    public int getCertificate_id() { return certificate_id; }
    public void setCertificate_id(int certificate_id) { this.certificate_id = certificate_id; }

    public LocalDate getIssue_date() { return issue_date; }
    public void setIssue_date(LocalDate issue_date) { this.issue_date = issue_date; }

    public String getVerification_code() { return verification_code; }
    public void setVerification_code(String verification_code) { this.verification_code = verification_code; }

    public Learner getLearner() { return learner; }
    public void setLearner(Learner learner) { this.learner = learner; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }
}
