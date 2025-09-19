package ra.md4_ss07_ex01.model.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "category_table")
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long cateId;
    @Column(unique = true, nullable = false, length = 100)
    private String cateName;
    @Column(nullable = false, length = 100)
    private String description;
    @Column(nullable = false)
    private Boolean status;
    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL)
    List<Product> products;
}
