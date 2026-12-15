package entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "certificate")
public class Certificate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "certificate_id")
    private Integer certificateId;

    @Column(name = "issue_date", nullable = false)
    private LocalDate issueDate;

    // Unique code used to verify the certificate
    @Column(name = "verification_code", nullable = false, unique = true, length = 100)
    private String verificationCode;

    // Many Certificates belong to One Learner (EARNS)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "learner_id", nullable = false)
    private Learner learner;

    // Many Certificates are issued for One Course (CERTIFIES)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    public Certificate() {}

    public Integer getCertificateId() { return certificateId; }
    public void setCertificateId(Integer certificateId) { this.certificateId = certificateId; }

    public LocalDate getIssueDate() { return issueDate; }
    public void setIssueDate(LocalDate issueDate) { this.issueDate = issueDate; }

    public String getVerificationCode() { return verificationCode; }
    public void setVerificationCode(String verificationCode) { this.verificationCode = verificationCode; }

    public Learner getLearner() { return learner; }
    public void setLearner(Learner learner) { this.learner = learner; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public static Certificate insertCertificate(EntityManager em, LocalDate issueDate, String verificationCode,
                                                Learner learner, Course course) {
        Certificate certificate = new Certificate();
        certificate.setIssueDate(issueDate);
        certificate.setVerificationCode(verificationCode);
        certificate.setLearner(learner);
        certificate.setCourse(course);
        if (learner != null) learner.getCertificates().add(certificate);
        if (course != null) course.getCertificates().add(certificate);
        em.persist(certificate);
        return certificate;
    }
}
