package entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.hibernate.annotations.Check;

@Entity
@Table(name = "coupon")
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "coupon_id")
    private Integer couponId;

    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;

    @Column(name = "discount_percent", nullable = false, precision = 5, scale = 2)
    @Check(constraints = "discount_percent > 0 AND discount_percent <= 100")
    private BigDecimal discountPercent;

    @Column(name = "expiry_date", nullable = false)
    private LocalDate expiryDate;

    // One Coupon can be used in Many Payments (APPLIES_TO)
    @OneToMany(mappedBy = "coupon")
    private List<Payment> payments = new ArrayList<>();

    public Coupon() {}

    public List<Payment> getPayments() { return payments; }

    public Integer getCouponId() { return couponId; }
    public void setCouponId(Integer couponId) { this.couponId = couponId; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public BigDecimal getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(BigDecimal discountPercent) { this.discountPercent = discountPercent; }

    public LocalDate getExpiryDate() { return expiryDate; }
    public void setExpiryDate(LocalDate expiryDate) { this.expiryDate = expiryDate; }

    public static Coupon insertCoupon(EntityManager em, String code, BigDecimal discountPercent, LocalDate expiryDate) {
        Coupon coupon = new Coupon();
        coupon.setCode(code);
        coupon.setDiscountPercent(discountPercent);
        coupon.setExpiryDate(expiryDate);
        em.persist(coupon);
        return coupon;
    }
}
