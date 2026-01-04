package org.msroka.przepisnik.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.List;
@Entity
@Data
public class Ingredient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Nazwa składnika wymagana")
    private String name;

    @ManyToOne
    @JoinColumn(name = "unit_id")
    private Unit unit;

    private boolean vegetarian;

}
