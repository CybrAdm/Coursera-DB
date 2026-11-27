import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "lesson")
public class Lesson implements Serializable {

    @Id
    @ManyToOne
    @JoinColumns({
        @JoinColumn(name = "course_id", referencedColumnName = "course_id"),
        @JoinColumn(name = "module_no", referencedColumnName = "module_no")
    })
    private Module module;

    @Id
    @Column(name = "lesson_no")
    private int lesson_no;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    @Column(name = "type", length = 50)
    private String type;

    @Column(name = "duration")
    private Integer duration;

    public Lesson() {}

    public Module getModule() { return module; }
    public void setModule(Module module) { this.module = module; }

    public int getLesson_no() { return lesson_no; }
    public void setLesson_no(int lesson_no) { this.lesson_no = lesson_no; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
}
