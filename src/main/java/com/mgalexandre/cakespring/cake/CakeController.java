package com.mgalexandre.cakespring.cake;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "api/v1/cakes")
public class CakeController {
    private final CakeService cakeService;

    @Autowired
    public CakeController(CakeService cakeService) {
        this.cakeService = cakeService;
    }

    @GetMapping
    public List<Cake> getCakes(
            @RequestParam(required = false) String ingredient) {
        if (ingredient != null) {
            return cakeService.getCakesByIngredients(ingredient);
        } else {
            return cakeService.getCakes();
        }
    }
}
