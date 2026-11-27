package entity;
import jakarta.persistence.*;

@Entity
@Table(name = "lesson")
public class Lesson {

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
    private int duration;

    public Lesson() {
    }
}