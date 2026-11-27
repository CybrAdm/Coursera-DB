import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "course")
public class Course {

    @Id
    @Column(name = "course_id")
    private int course_id;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    @Column(name = "level", length = 50)
    private String level;

    @Column(name = "price", nullable = false, precision = 8, scale = 2)
    private BigDecimal price;

    @Column(name = "language", length = 50)
    private String language;

    @ManyToOne
    @JoinColumn(name = "university_id", nullable = false)
    private University university;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    public Course() {}

    public int getCourse_id() { return course_id; }
    public void setCourse_id(int course_id) { this.course_id = course_id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getLevel() { return level; }
    public void setLevel(String level) { this.level = level; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public University getUniversity() { return university; }
    public void setUniversity(University university) { this.university = university; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}
