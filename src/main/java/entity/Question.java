package entity;

import jakarta.persistence.*;
import java.io.Serializable;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "question")
public class Question implements Serializable {

    // Weak entity: owner Quiz is part of the composite key (HAS_QUESTION)
    @Id
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "quiz_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private Quiz quiz;

    // Partial key: question number inside its quiz
    @Id
    @Column(name = "question_no", nullable = false)
    private int questionNo;

    @Column(name = "text", nullable = false, length = 500)
    private String text;

    @Column(name = "correct_answer", nullable = false, length = 255)
    private String correctAnswer;

    public Question() {}

    public Quiz getQuiz() { return quiz; }
    public void setQuiz(Quiz quiz) { this.quiz = quiz; }

    public int getQuestionNo() { return questionNo; }
    public void setQuestionNo(int questionNo) { this.questionNo = questionNo; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public String getCorrectAnswer() { return correctAnswer; }
    public void setCorrectAnswer(String correctAnswer) { this.correctAnswer = correctAnswer; }

    public static Question insertQuestion(EntityManager em, Quiz quiz, int questionNo, String text, String correctAnswer) {
        Question question = new Question();
        question.setQuiz(quiz);
        question.setQuestionNo(questionNo);
        question.setText(text);
        question.setCorrectAnswer(correctAnswer);
        if (quiz != null) quiz.getQuestions().add(question);
        em.persist(question);
        return question;
    }
}
