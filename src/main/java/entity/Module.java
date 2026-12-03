package entity;

import jakarta.persistence.*;
import java.io.Serializable;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "module")
public class Module implements Serializable {

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Course course;

    @Id
    @Column(name = "module_no", nullable = false)
    private int moduleNo;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    public Module() {}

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
        em.persist(module);
        return module;
    }
}
