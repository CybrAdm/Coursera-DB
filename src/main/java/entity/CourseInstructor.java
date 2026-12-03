package entity;

import jakarta.persistence.*;
import java.io.Serializable;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "course_instructor")
public class CourseInstructor implements Serializable {

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Course course;

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "instructor_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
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

    public static CourseInstructor insertCourseInstructor(EntityManager em, Course course, Instructor instructor, String role) {
        CourseInstructor courseInstructor = new CourseInstructor();
        courseInstructor.setCourse(course);
        courseInstructor.setInstructor(instructor);
        courseInstructor.setRole(role);
        em.persist(courseInstructor);
        return courseInstructor;
    }
}
