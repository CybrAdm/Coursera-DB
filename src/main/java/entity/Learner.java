package entity;

import jakarta.persistence.*;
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

    public Learner() {}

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
        em.persist(learner);
        return learner;
    }
}
