package entity;
import jakarta.persistence.*;

@Entity
@Table(name = "module")
public class Module {

    @Id
    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @Id
    @Column(name = "module_no")
    private int module_no;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    public Module() {
    }
}
