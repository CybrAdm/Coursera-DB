import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;

@Entity
@Table(name = "instructor")
public class Instructor implements Serializable {

    @Id
    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Column(name = "bio", length = 500)
    private String bio;

    @Column(name = "rating", precision = 3, scale = 2)
    private BigDecimal rating;

    @ManyToOne
    @JoinColumn(name = "university_id")
    private University university;

    public Instructor() {}

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public BigDecimal getRating() { return rating; }
    public void setRating(BigDecimal rating) { this.rating = rating; }

    public University getUniversity() { return university; }
    public void setUniversity(University university) { this.university = university; }
}
