package entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "instructor")
public class Instructor {

    // Primary key is the same as the User's id (shared primary key)
    @Id
    @Column(name = "user_id")
    private Integer userId;

    // Each Instructor IS-A User; @MapsId copies the user's id
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId
    @JoinColumn(name = "user_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User user;

    @Column(name = "bio", length = 500)
    private String bio;

    @Column(name = "rating", precision = 3, scale = 2)
    @Check(constraints = "rating >= 0 AND rating <= 5")
    private BigDecimal rating;

    // Many Instructors work at One University (WORKS_AT)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "university_id")
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private University university;

    // Many-to-Many with Course through course_instructor (TEACHES)
    @OneToMany(mappedBy = "instructor", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CourseInstructor> courseInstructors = new ArrayList<>();

    public Instructor() {}

    public List<CourseInstructor> getCourseInstructors() { return courseInstructors; }

    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }

    public BigDecimal getRating() { return rating; }
    public void setRating(BigDecimal rating) { this.rating = rating; }

    public University getUniversity() { return university; }
    public void setUniversity(University university) { this.university = university; }

    public static Instructor insertInstructor(EntityManager em, User user, String bio, BigDecimal rating, University university) {
        Instructor instructor = new Instructor();
        instructor.setUser(user);
        instructor.setBio(bio);
        instructor.setRating(rating);
        instructor.setUniversity(university);
        if (university != null) university.getInstructors().add(instructor);
        if (user != null) user.setInstructor(instructor);
        em.persist(instructor);
        return instructor;
    }
}
