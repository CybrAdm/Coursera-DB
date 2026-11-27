import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "coupon")
public class Coupon {

    @Id
    @Column(name = "coupon_id")
    private int coupon_id;

    @Column(name = "code", nullable = false, unique = true, length = 50)
    private String code;

    @Column(name = "discount_percent", nullable = false, precision = 5, scale = 2)
    private BigDecimal discount_percent;

    @Column(name = "expiry_date", nullable = false)
    private LocalDate expiry_date;

    public Coupon() {}

    public int getCoupon_id() { return coupon_id; }
    public void setCoupon_id(int coupon_id) { this.coupon_id = coupon_id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public BigDecimal getDiscount_percent() { return discount_percent; }
    public void setDiscount_percent(BigDecimal discount_percent) { this.discount_percent = discount_percent; }

    public LocalDate getExpiry_date() { return expiry_date; }
    public void setExpiry_date(LocalDate expiry_date) { this.expiry_date = expiry_date; }
}
