package entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "module")
public class Module implements Serializable {

    // Weak entity: owner Course is part of the composite key (HAS_MODULE)
    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Course course;

    // Partial key: module number inside its course
    @Id
    @Column(name = "module_no", nullable = false)
    private int moduleNo;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    // One Module has Many Lessons (HAS_LESSON)
    @OneToMany(mappedBy = "module", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Lesson> lessons = new ArrayList<>();

    // One Module has Many Quizzes (HAS_QUIZ)
    @OneToMany(mappedBy = "module", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Quiz> quizzes = new ArrayList<>();

    public Module() {}

    public List<Lesson> getLessons() { return lessons; }
    public List<Quiz> getQuizzes() { return quizzes; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public int getModuleNo() { return moduleNo; }
    public void setModuleNo(int moduleNo) { this.moduleNo = moduleNo; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public static Module insertModule(EntityManager em, Course course, int moduleNo, String title) {
        Module module = new Module();
        module.setCourse(course);
        module.setModuleNo(moduleNo);
        module.setTitle(title);
        if (course != null) course.getModules().add(module);
        em.persist(module);
        return module;
    }
}
