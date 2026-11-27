import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "learner_phone")
public class LearnerPhone implements Serializable {

    @Id
    @ManyToOne
    @JoinColumn(name = "learner_id")
    private Learner learner;

    @Id
    @Column(name = "phone", length = 20)
    private String phone;

    public LearnerPhone() {}

    public Learner getLearner() { return learner; }
    public void setLearner(Learner learner) { this.learner = learner; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
