package com.mgalexandre.cakespring.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.sql.Timestamp;
import java.util.List;

@Setter
@Getter
@Entity
public class Cake {
    @Id
    private Long id;
    private String name;
    private List<String> ingredients;
    private Timestamp created_at;
}
