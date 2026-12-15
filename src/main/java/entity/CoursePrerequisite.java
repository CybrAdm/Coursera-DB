package entity;

import jakarta.persistence.*;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "course_prerequisite", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"course_id", "prerequisite_course_id"})
})
@Check(constraints = "course_id <> prerequisite_course_id")
public class CoursePrerequisite {

    // Surrogate key; a course cannot be its own prerequisite (see @Check)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // The course that has the requirement (PREREQUISITE_OF)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Course course;

    // The course that must be taken first (recursive relationship on Course)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "prerequisite_course_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Course prerequisiteCourse;

    public CoursePrerequisite() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public Course getPrerequisiteCourse() { return prerequisiteCourse; }
    public void setPrerequisiteCourse(Course prerequisiteCourse) { this.prerequisiteCourse = prerequisiteCourse; }

    public static CoursePrerequisite insertCoursePrerequisite(EntityManager em, Course course, Course prerequisiteCourse) {
        if (course == prerequisiteCourse || (course != null && prerequisiteCourse != null
                && course.getCourseId() != null && course.getCourseId().equals(prerequisiteCourse.getCourseId()))) {
            throw new IllegalArgumentException("A course cannot be a prerequisite of itself.");
        }
        CoursePrerequisite prerequisite = new CoursePrerequisite();
        prerequisite.setCourse(course);
        prerequisite.setPrerequisiteCourse(prerequisiteCourse);
        if (course != null) course.getPrerequisites().add(prerequisite);
        if (prerequisiteCourse != null) prerequisiteCourse.getRequiredFor().add(prerequisite);
        em.persist(prerequisite);
        return prerequisite;
    }
}
