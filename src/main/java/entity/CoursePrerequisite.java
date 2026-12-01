package entity;

import jakarta.persistence.*;
import java.io.Serializable;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "course_prerequisite")
@Check(constraints = "course_id <> prerequisite_course_id")
public class CoursePrerequisite implements Serializable {

    @Id
    @ManyToOne
    @JoinColumn(name = "course_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Course course;

    @Id
    @ManyToOne
    @JoinColumn(name = "prerequisite_course_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Course prerequisiteCourse;

    public CoursePrerequisite() {}

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public Course getPrerequisiteCourse() { return prerequisiteCourse; }
    public void setPrerequisiteCourse(Course prerequisiteCourse) { this.prerequisiteCourse = prerequisiteCourse; }

    public static void insertCoursePrerequisite(EntityManager em, Course course, Course prerequisiteCourse) {
        CoursePrerequisite prerequisite = new CoursePrerequisite();
        prerequisite.setCourse(course);
        prerequisite.setPrerequisiteCourse(prerequisiteCourse);
        em.persist(prerequisite);
    }
}
