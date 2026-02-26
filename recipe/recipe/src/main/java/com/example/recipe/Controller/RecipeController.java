package com.example.recipe.Controller;

import com.example.recipe.dtos.RecipeRequestDto;
import com.example.recipe.entity.RecipeEntity;
import com.example.recipe.service.RecipeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/recipe")
public class RecipeController {

    private RecipeService service;

    public RecipeController(RecipeService service)
    {
        this.service=service;
    }

    @GetMapping("/save")
    public ResponseEntity<String> test()
    {
        try {
           service.parseAndSave();
            return ResponseEntity.ok("parsed and saved");
        }catch(Exception e)
        {
            e.printStackTrace();
            return ResponseEntity.status(500).body("could not parse");
        }
    }

    @PostMapping
    public ResponseEntity<String> createRecipe(
            @Valid @RequestBody RecipeRequestDto dto) {

        if(dto.getTitle().isBlank() || dto.getPrepTime()==null || dto.getCookTime()==null||dto.getCuisine().isBlank())
        {
            return ResponseEntity.status(404).body("One/more of the following fields is/are missing: title,prepTime,cookTime,cuisine");
        }

        service.createRecipe(dto);

        return ResponseEntity.ok("saved");
    }

    @GetMapping("/top")
    public ResponseEntity<Map<String, Object>> getTopRecipes(@RequestParam(defaultValue = "5") int limit) {

        List<RecipeEntity> recipes = service.getTopRecipes(limit);

        Map<String, Object> response = new HashMap<>();
        response.put("data", recipes);

        return ResponseEntity.ok(response);
    }

}
