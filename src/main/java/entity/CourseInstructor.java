import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "course_instructor")
public class CourseInstructor implements Serializable {

    @Id
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @Id
    @ManyToOne
    @JoinColumn(name = "instructor_id")
    private Instructor instructor;

    @Column(name = "role", length = 50)
    private String role;

    public CourseInstructor() {}

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
