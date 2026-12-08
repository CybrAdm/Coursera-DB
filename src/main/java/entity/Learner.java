package entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.time.Period;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "learner")
public class Learner {

    @Id
    @Column(name = "user_id")
    private Integer userId;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId
    @JoinColumn(name = "user_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @Column(name = "country", length = 50)
    private String country;

    @Column(name = "birth_date")
    private LocalDate birthDate;

    @OneToMany(mappedBy = "learner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LearnerPhone> phones = new ArrayList<>();

    @OneToMany(mappedBy = "learner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Enrollment> enrollments = new ArrayList<>();

    @OneToMany(mappedBy = "learner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Review> reviews = new ArrayList<>();

    @OneToMany(mappedBy = "learner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Certificate> certificates = new ArrayList<>();

    @OneToMany(mappedBy = "learner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Payment> payments = new ArrayList<>();

    @OneToMany(mappedBy = "learner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LessonCompletion> lessonCompletions = new ArrayList<>();

    @OneToMany(mappedBy = "learner", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuizAttempt> quizAttempts = new ArrayList<>();

    public Learner() {}

    public List<LearnerPhone> getPhones() { return phones; }
    public List<Enrollment> getEnrollments() { return enrollments; }
    public List<Review> getReviews() { return reviews; }
    public List<Certificate> getCertificates() { return certificates; }
    public List<Payment> getPayments() { return payments; }
    public List<LessonCompletion> getLessonCompletions() { return lessonCompletions; }
    public List<QuizAttempt> getQuizAttempts() { return quizAttempts; }

    @Transient
    public Integer getAge() {
        return birthDate == null ? null : Period.between(birthDate, LocalDate.now()).getYears();
    }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public static Learner insertLearner(EntityManager em, User user, String country, LocalDate birthDate) {
        Learner learner = new Learner();
        learner.setUser(user);
        learner.setCountry(country);
        learner.setBirthDate(birthDate);
        if (user != null) user.setLearner(learner);
        em.persist(learner);
        return learner;
    }
}
