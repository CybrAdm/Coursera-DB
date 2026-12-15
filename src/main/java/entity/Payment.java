package entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "payment")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "payment_id")
    private Integer paymentId;

    @Column(name = "amount", nullable = false, precision = 8, scale = 2)
    @Check(constraints = "amount >= 0")
    private BigDecimal amount;

    @Column(name = "method", nullable = false, length = 50)
    private String method;

    @Column(name = "date", nullable = false)
    private LocalDate date;

    @Column(name = "status", nullable = false, length = 50)
    @Check(constraints = "status IN ('Pending', 'Completed', 'Failed', 'Refunded')")
    private String status;

    // Many Payments are made by One Learner (PAYS_FOR)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "learner_id", nullable = false)
    private Learner learner;

    // Many Payments are for One Course (PAYS_FOR)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "course_id", nullable = false)
    private Course course;

    // Optional: a Payment may use One Coupon (APPLIES_TO); set to NULL if the coupon is deleted
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "coupon_id")
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Coupon coupon;

    public Payment() {}

    public Integer getPaymentId() { return paymentId; }
    public void setPaymentId(Integer paymentId) { this.paymentId = paymentId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Learner getLearner() { return learner; }
    public void setLearner(Learner learner) { this.learner = learner; }

    public Course getCourse() { return course; }
    public void setCourse(Course course) { this.course = course; }

    public Coupon getCoupon() { return coupon; }
    public void setCoupon(Coupon coupon) { this.coupon = coupon; }

    public static Payment insertPayment(EntityManager em, BigDecimal amount, String method, LocalDate date,
                                        String status, Learner learner, Course course, Coupon coupon) {
        Payment payment = new Payment();
        payment.setAmount(amount);
        payment.setMethod(method);
        payment.setDate(date);
        payment.setStatus(status);
        payment.setLearner(learner);
        payment.setCourse(course);
        payment.setCoupon(coupon);
        if (learner != null) learner.getPayments().add(payment);
        if (course != null) course.getPayments().add(payment);
        if (coupon != null) coupon.getPayments().add(payment);
        em.persist(payment);
        return payment;
    }
}
