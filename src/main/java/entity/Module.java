import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "module")
public class Module implements Serializable {

    @Id
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @Id
    @Column(name = "module_no")
    private int module_no;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    public Module() {}

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public int getModule_no() { return module_no; }
    public void setModule_no(int module_no) { this.module_no = module_no; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}
