package entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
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

    // Many Courses are offered by One University (OFFERS)
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "university_id", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private University university;

    // Many Courses belong to One Category (CONTAINS)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id")
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Category category;

    // One Course has Many Modules (HAS_MODULE) - Module is a weak entity
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Module> modules = new ArrayList<>();

    // One Course has Many Enrollments (ENROLLS_IN)
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Enrollment> enrollments = new ArrayList<>();

    // One Course receives Many Reviews (REVIEW_OF)
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Review> reviews = new ArrayList<>();

    // One Course issues Many Certificates (CERTIFIES)
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Certificate> certificates = new ArrayList<>();

    // One Course has Many Payments (PAYS_FOR)
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Payment> payments = new ArrayList<>();

    // Many-to-Many with Instructor through course_instructor (TEACHES)
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CourseInstructor> courseInstructors = new ArrayList<>();

    // Courses this course requires (PREREQUISITE_OF)
    @OneToMany(mappedBy = "course", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CoursePrerequisite> prerequisites = new ArrayList<>();

    // Courses that require this course (reverse side of PREREQUISITE_OF)
    @OneToMany(mappedBy = "prerequisiteCourse", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CoursePrerequisite> requiredFor = new ArrayList<>();

    public Course() {}

    public List<Module> getModules() { return modules; }
    public List<Enrollment> getEnrollments() { return enrollments; }
    public List<Review> getReviews() { return reviews; }
    public List<Certificate> getCertificates() { return certificates; }
    public List<Payment> getPayments() { return payments; }
    public List<CourseInstructor> getCourseInstructors() { return courseInstructors; }
    public List<CoursePrerequisite> getPrerequisites() { return prerequisites; }
    public List<CoursePrerequisite> getRequiredFor() { return requiredFor; }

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
        if (university != null) university.getCourses().add(course);
        if (category != null) category.getCourses().add(course);
        em.persist(course);
        return course;
    }
}
