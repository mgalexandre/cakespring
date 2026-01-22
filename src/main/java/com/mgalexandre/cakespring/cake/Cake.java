package com.mgalexandre.cakespring.cake;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.List;

@Setter
@Getter
@Entity
@Table(name = "cakes")
public class Cake {
    @Id
    private Long id;
    private String name;
    private List<String> ingredients;
    private Timestamp created_at;
}
