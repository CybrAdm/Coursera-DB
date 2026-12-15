package entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Entity
@Table(name = "category")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "category_id")
    private Integer categoryId;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    // Self-referencing relationship (SUBCATEGORY_OF)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_category_id")
    @OnDelete(action = OnDeleteAction.SET_NULL)
    private Category parentCategory;

    @OneToMany(mappedBy = "parentCategory")
    private List<Category> subCategories = new ArrayList<>();

    // One Category contains Many Courses (CONTAINS)
    @OneToMany(mappedBy = "category")
    private List<Course> courses = new ArrayList<>();

    public Category() {}

    public List<Category> getSubCategories() { return subCategories; }
    public List<Course> getCourses() { return courses; }

    public Integer getCategoryId() { return categoryId; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Category getParentCategory() { return parentCategory; }
    public void setParentCategory(Category parentCategory) { this.parentCategory = parentCategory; }

    public static Category insertCategory(EntityManager em, String name, Category parentCategory) {
        Category category = new Category();
        category.setName(name);
        category.setParentCategory(parentCategory);
        if (parentCategory != null) parentCategory.getSubCategories().add(category);
        em.persist(category);
        return category;
    }
}
