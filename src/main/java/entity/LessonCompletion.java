package entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "lesson_completion", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"learner_id", "course_id", "module_no", "lesson_no"})
})
public class LessonCompletion {

    // Surrogate key; a learner completes the same lesson only once
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Many-to-Many bridge: the learner side (COMPLETES)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "learner_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Learner learner;

    // Many-to-Many bridge: the lesson side, uses Lesson's 3-column key
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
        @JoinColumn(name = "course_id", referencedColumnName = "course_id", nullable = false),
        @JoinColumn(name = "module_no", referencedColumnName = "module_no", nullable = false),
        @JoinColumn(name = "lesson_no", referencedColumnName = "lesson_no", nullable = false)
    })
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Lesson lesson;

    // Relationship attribute: when the lesson was completed
    @Column(name = "completion_date", nullable = false)
    private LocalDate completionDate;

    public LessonCompletion() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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
        if (learner != null) learner.getLessonCompletions().add(completion);
        if (lesson != null) lesson.getCompletions().add(completion);
        em.persist(completion);
        return completion;
    }
}
