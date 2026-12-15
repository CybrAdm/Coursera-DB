package entity;

import jakarta.persistence.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "course_instructor", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"course_id", "instructor_id"})
})
public class CourseInstructor {

    // Surrogate key; the (course_id, instructor_id) pair is kept unique
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many-to-Many bridge: the course side (TEACHES)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Course course;

    // Many-to-Many bridge: the instructor side (TEACHES)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "instructor_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Instructor instructor;

    // Relationship attribute: the instructor's role in this course
    @Column(name = "role", length = 50)
    private String role;

    public CourseInstructor() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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
        if (course != null) course.getCourseInstructors().add(courseInstructor);
        if (instructor != null) instructor.getCourseInstructors().add(courseInstructor);
        em.persist(courseInstructor);
        return courseInstructor;
    }
}
