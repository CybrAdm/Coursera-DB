package entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "quiz")
public class Quiz {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "quiz_id")
    private Integer quizId;

    // Many Quizzes belong to One Module (HAS_QUIZ), using Module's 2-column key
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumns({
        @JoinColumn(name = "course_id", referencedColumnName = "course_id", nullable = false),
        @JoinColumn(name = "module_no", referencedColumnName = "module_no", nullable = false)
    })
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Module module;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    @Column(name = "pass_score", nullable = false, precision = 5, scale = 2)
    @Check(constraints = "pass_score >= 0 AND pass_score <= 100")
    private BigDecimal passScore;

    // One Quiz has Many Questions (HAS_QUESTION) - Question is a weak entity
    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Question> questions = new ArrayList<>();

    // One Quiz has Many Attempts by learners (ATTEMPTS)
    @OneToMany(mappedBy = "quiz", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<QuizAttempt> attempts = new ArrayList<>();

    public Quiz() {}

    public List<Question> getQuestions() { return questions; }
    public List<QuizAttempt> getAttempts() { return attempts; }

    public Integer getQuizId() { return quizId; }
    public void setQuizId(Integer quizId) { this.quizId = quizId; }

    public Module getModule() { return module; }
    public void setModule(Module module) { this.module = module; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public BigDecimal getPassScore() { return passScore; }
    public void setPassScore(BigDecimal passScore) { this.passScore = passScore; }

    public static Quiz insertQuiz(EntityManager em, Module module, String title, BigDecimal passScore) {
        Quiz quiz = new Quiz();
        quiz.setModule(module);
        quiz.setTitle(title);
        quiz.setPassScore(passScore);
        if (module != null) module.getQuizzes().add(quiz);
        em.persist(quiz);
        return quiz;
    }
}
