import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "quiz")
public class Quiz {

    @Id
    @Column(name = "quiz_id")
    private int quiz_id;

    @ManyToOne
    @JoinColumns({
        @JoinColumn(name = "course_id", referencedColumnName = "course_id", nullable = false),
        @JoinColumn(name = "module_no", referencedColumnName = "module_no", nullable = false)
    })
    private Module module;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    @Column(name = "pass_score", nullable = false, precision = 5, scale = 2)
    private BigDecimal pass_score;

    public Quiz() {}

    public int getQuiz_id() { return quiz_id; }
    public void setQuiz_id(int quiz_id) { this.quiz_id = quiz_id; }

    public Module getModule() { return module; }
    public void setModule(Module module) { this.module = module; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public BigDecimal getPass_score() { return pass_score; }
    public void setPass_score(BigDecimal pass_score) { this.pass_score = pass_score; }
}
