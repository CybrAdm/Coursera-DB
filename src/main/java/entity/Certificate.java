package entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "certificate")
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "certificate_id")
    private int certificateId;

    @Column(name = "issue_date", nullable = false)
    private LocalDate issueDate;

    @Column(name = "verification_code", nullable = false, unique = true, length = 100)
    private String verificationCode;

    @ManyToOne
    @JoinColumn(name = "learner_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Learner learner;

    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Course course;

    public Certificate() {}

    public int getCertificateId() { return certificateId; }
    public void setCertificateId(int certificateId) { this.certificateId = certificateId; }

    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }

    public String getVerificationCode() { return verificationCode; }
    public void setVerificationCode(String verificationCode) { this.verificationCode = verificationCode; }

    public Learner getLearner() { return learner; }
    public void setLearner(Learner learner) { this.learner = learner; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public static void insertCertificate(EntityManager em, LocalDate issueDate, String verificationCode,
                                         Learner learner, Course course) {
        Certificate certificate = new Certificate();
        certificate.setIssueDate(issueDate);
        certificate.setVerificationCode(verificationCode);
        certificate.setLearner(learner);
        certificate.setCourse(course);
        em.persist(certificate);
    }
}
