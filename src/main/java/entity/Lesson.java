package entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "lesson")
public class Lesson implements Serializable {

    // Weak entity: owner Module (course_id + module_no) is part of the composite key (HAS_LESSON)
    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
        @JoinColumn(name = "course_id", referencedColumnName = "course_id", nullable = false),
        @JoinColumn(name = "module_no", referencedColumnName = "module_no", nullable = false)
    })
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Module module;

    // Partial key: lesson number inside its module
    @Id
    @Column(name = "lesson_no", nullable = false)
    private int lessonNo;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    @Column(name = "type", length = 50)
    private String type;

    @Column(name = "duration")
    @Check(constraints = "duration >= 0")
    private Integer duration;

    // One Lesson can be completed by Many Learners (COMPLETES)
    @OneToMany(mappedBy = "lesson", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LessonCompletion> completions = new ArrayList<>();

    public Lesson() {}

    public List<LessonCompletion> getCompletions() { return completions; }

    public Module getModule() { return module; }
    public void setModule(Module module) { this.module = module; }

    public int getLessonNo() { return lessonNo; }
    public void setLessonNo(int lessonNo) { this.lessonNo = lessonNo; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }

    public static Lesson insertLesson(EntityManager em, Module module, int lessonNo, String title,
                                      String type, Integer duration) {
        Lesson lesson = new Lesson();
        lesson.setModule(module);
        lesson.setLessonNo(lessonNo);
        lesson.setTitle(title);
        lesson.setType(type);
        lesson.setDuration(duration);
        if (module != null) module.getLessons().add(lesson);
        em.persist(lesson);
        return lesson;
    }
}
