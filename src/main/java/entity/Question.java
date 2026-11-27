import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "question")
public class Question implements Serializable {

    @Id
    @ManyToOne
    @JoinColumn(name = "quiz_id")
    private Quiz quiz;

    @Id
    @Column(name = "question_no")
    private int question_no;

    @Column(name = "text", nullable = false, length = 500)
    private String text;

    @Column(name = "correct_answer", nullable = false, length = 255)
    private String correct_answer;

    public Question() {}

    public Quiz getQuiz() { return quiz; }
    public void setQuiz(Quiz quiz) { this.quiz = quiz; }

    public int getQuestion_no() { return question_no; }
    public void setQuestion_no(int question_no) { this.question_no = question_no; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public String getCorrect_answer() { return correct_answer; }
    public void setCorrect_answer(String correct_answer) { this.correct_answer = correct_answer; }
}
