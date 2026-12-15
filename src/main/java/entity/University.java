package entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "university")
public class University {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "university_id")
    private Integer universityId;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "country", nullable = false, length = 50)
    private String country;

    @Column(name = "website", length = 150)
    private String website;

    // One University offers Many Courses (OFFERS)
    @OneToMany(mappedBy = "university", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Course> courses = new ArrayList<>();

    // One University has Many Instructors (WORKS_AT)
    @OneToMany(mappedBy = "university")
    private List<Instructor> instructors = new ArrayList<>();

    public University() {}

    public List<Course> getCourses() { return courses; }
    public List<Instructor> getInstructors() { return instructors; }

    public Integer getUniversityId() { return universityId; }
    public void setUniversityId(Integer universityId) { this.universityId = universityId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }

    public static University insertUniversity(EntityManager em, String name, String country, String website) {
        University university = new University();
        university.setName(name);
        university.setCountry(country);
        university.setWebsite(website);
        em.persist(university);
        return university;
    }
}
