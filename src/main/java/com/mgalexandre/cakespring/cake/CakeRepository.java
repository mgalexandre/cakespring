package com.mgalexandre.cakespring.cake;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CakeRepository extends JpaRepository<Cake, String> {
    Optional<Cake> findByName(String name);
}
