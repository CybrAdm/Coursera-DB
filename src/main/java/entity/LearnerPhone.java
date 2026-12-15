package entity;

import jakarta.persistence.*;
import java.io.Serializable;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "learner_phone")
public class LearnerPhone implements Serializable {

    // Composite key part 1: the learner who owns the phone
    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "learner_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Learner learner;

    // Composite key part 2: the phone number itself
    @Id
    @Column(name = "phone", nullable = false, length = 20)
    private String phone;

    public LearnerPhone() {}

    public Learner getLearner() { return learner; }
    public void setLearner(Learner learner) { this.learner = learner; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public static LearnerPhone insertLearnerPhone(EntityManager em, Learner learner, String phone) {
        LearnerPhone learnerPhone = new LearnerPhone();
        learnerPhone.setLearner(learner);
        learnerPhone.setPhone(phone);
        if (learner != null) learner.getPhones().add(learnerPhone);
        em.persist(learnerPhone);
        return learnerPhone;
    }
}
