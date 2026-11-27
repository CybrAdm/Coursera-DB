import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "lesson_completion")
public class LessonCompletion implements Serializable {

    @Id
    @ManyToOne
    @JoinColumn(name = "learner_id")
    private Learner learner;

    @Id
    @ManyToOne
    @JoinColumns({
        @JoinColumn(name = "course_id", referencedColumnName = "course_id"),
        @JoinColumn(name = "module_no", referencedColumnName = "module_no"),
        @JoinColumn(name = "lesson_no", referencedColumnName = "lesson_no")
    })
    private Lesson lesson;

    @Column(name = "completion_date", nullable = false)
    private LocalDate completion_date;

    public LessonCompletion() {}

    public Learner getLearner() { return learner; }
    public void setLearner(Learner learner) { this.learner = learner; }

    public Lesson getLesson() { return lesson; }
    public void setLesson(Lesson lesson) { this.lesson = lesson; }

    public LocalDate getCompletion_date() { return completion_date; }
    public void setCompletion_date(LocalDate completion_date) { this.completion_date = completion_date; }
}
