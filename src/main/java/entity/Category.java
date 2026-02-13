package entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "categories")
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer bookId;

    @Column(name = "category_name", nullable = false, length = 100)
    @NotNull(message = "Category name cannot be null")
    @Size(max = 100, message = "Category name cannot exceed 100 characters")
    private String categoryName;

    @Column(name = "product_description", length = 255)
    private String description;

}
