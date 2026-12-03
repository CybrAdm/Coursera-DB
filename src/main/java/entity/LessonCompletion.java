package entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "lesson_completion")
public class LessonCompletion implements Serializable {

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "learner_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Learner learner;

    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
        @JoinColumn(name = "course_id", referencedColumnName = "course_id", nullable = false),
        @JoinColumn(name = "module_no", referencedColumnName = "module_no", nullable = false),
        @JoinColumn(name = "lesson_no", referencedColumnName = "lesson_no", nullable = false)
    })
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Lesson lesson;

    @Column(name = "completion_date", nullable = false)
    private LocalDate completionDate;

    public LessonCompletion() {}

    public Learner getLearner() { return learner; }
    public void setLearner(Learner learner) { this.learner = learner; }

    public Lesson getLesson() { return lesson; }
    public void setLesson(Lesson lesson) { this.lesson = lesson; }

    public LocalDate getCompletionDate() { return completionDate; }
    public void setCompletionDate(LocalDate completionDate) { this.completionDate = completionDate; }

    public static LessonCompletion insertLessonCompletion(EntityManager em, Learner learner, Lesson lesson, LocalDate completionDate) {
        LessonCompletion completion = new LessonCompletion();
        completion.setLearner(learner);
        completion.setLesson(lesson);
        completion.setCompletionDate(completionDate);
        em.persist(completion);
        return completion;
    }
}
