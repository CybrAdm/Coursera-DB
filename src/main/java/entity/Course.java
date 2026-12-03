package entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import org.hibernate.annotations.Check;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "course")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "course_id")
    private Integer courseId;

    @Column(name = "title", nullable = false, length = 150)
    private String title;

    @Column(name = "level", length = 50)
    private String level;

    @Column(name = "price", nullable = false, precision = 8, scale = 2)
    @Check(constraints = "price >= 0")
    private BigDecimal price;

    @Column(name = "language", length = 50)
    private String language;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "university_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private University university;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Category category;

    public Course() {}

    public Integer getCourseId() { return courseId; }
    public void setCourseId(Integer courseId) { this.courseId = courseId; }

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

    public static Course insertCourse(EntityManager em, String title, String level, BigDecimal price,
                                      String language, University university, Category category) {
        Course course = new Course();
        course.setTitle(title);
        course.setLevel(level);
        course.setPrice(price);
        course.setLanguage(language);
        course.setUniversity(university);
        course.setCategory(category);
        em.persist(course);
        return course;
    }
}
