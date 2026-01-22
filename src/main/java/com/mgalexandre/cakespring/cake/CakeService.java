package com.mgalexandre.cakespring.cake;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class CakeService {
    private final CakeRepository cakeRepository;

    @Autowired
    public CakeService(CakeRepository cakeRepository) {
        this.cakeRepository = cakeRepository;
    }


    public List<Cake> getCakes() {
        return cakeRepository.findAll();
    }

    public List<Cake> getCakesByIngredients(String ingredient) {
        return cakeRepository.findAll().stream().filter(cake -> ingredient.contains((CharSequence) cake.getIngredients())).collect(Collectors.toList());
    }
}
