import jakarta.persistence.*;

@Entity
@Table(name = "university")
public class University {

    @Id
    @Column(name = "university_id")
    private int university_id;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "country", nullable = false, length = 50)
    private String country;

    @Column(name = "website", length = 150)
    private String website;

    public University() {}

    public int getUniversity_id() { return university_id; }
    public void setUniversity_id(int university_id) { this.university_id = university_id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getWebsite() { return website; }
    public void setWebsite(String website) { this.website = website; }
}
