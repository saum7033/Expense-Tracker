package com.example.expense_tracker.entity;
import jakarta.persistence.*;
        import lombok.*;

        import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false,length=255)
    private String description;

    @Column(nullable=false,precision=10,scale=2)
    private BigDecimal amount;

    @Column(nullable=false)
    private LocalDate date;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(
            name="category_id",
            nullable=false
    )
    private Category category;
}