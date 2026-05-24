package com.example.expense_tracker.entity;
import jakarta.persistence.*;
        import lombok.*;

        import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(
        name="categories",
        uniqueConstraints = @UniqueConstraint(
                columnNames="name"
        )
)
public class Category {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false,length=50)
    private String name;

    @OneToMany(mappedBy="category")
    private List<Expense> expenses;
}