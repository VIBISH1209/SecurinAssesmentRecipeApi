package com.example.recipe.service;

import com.example.recipe.dtos.NutrientDto;
import com.example.recipe.dtos.Recipe;
import com.example.recipe.dtos.RecipeRequestDto;
import com.example.recipe.entity.Nutrient;
import com.example.recipe.entity.RecipeEntity;
import com.example.recipe.repository.RecipeRepository;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;


import java.io.File;
import java.util.List;
import java.util.Map;

@Service
public class RecipeService {

    private RecipeRepository repo;
    public RecipeService(RecipeRepository repo)
    {
        this.repo=repo;
    }

    File file=new File("C:/Users/USER/Downloads/US_recipes_null.json");

    ObjectMapper mapper=new ObjectMapper();





    public void parseAndSave() throws Exception
    {

        Map<String,Recipe> dto=mapper.readValue(file, new TypeReference<Map<String,Recipe>>(){});


        if(dto==null || dto.isEmpty()) return;

        for(Map.Entry<String,Recipe> entry:dto.entrySet())
        {
                Recipe recipe=entry.getValue();

                String title= recipe.getTitle();
                String cuisine= recipe.getCuisine();

                Integer prepTime= recipe.getPrepTime();
                Integer cookTime= recipe.getCookTime();

                int prep=(prepTime!=null)? prepTime:0;
                int cook=(cookTime!=null)? cookTime:0;


                int totalTime=prep+cook;
                String description= recipe.getDescription();
               Float rating=recipe.getRating();
               String serves= recipe.getServes();
                String calories=null;
                String carbohydrates=null;
                String protien=null;
                String fat=null;
                Nutrient nutrient=null;
                NutrientDto nutrientDto=recipe.getNutrients();

                if(nutrientDto!=null)
                {
                    nutrient=new Nutrient();
                    nutrient.setCalories(nutrientDto.getCalories());
                    nutrient.setCarboHydratesContent(nutrientDto.getCarbohydrateContent());
                    nutrient.setFatContent(nutrientDto.getFatContent());
                    nutrient.setProteinContent(nutrientDto.getProteinContent());
                }

                RecipeEntity entity=new RecipeEntity();





                entity.setTitle(title);
                entity.setCuisine(cuisine);
                entity.setRating(rating);
                entity.setTotalTime(totalTime);
                entity.setPrepTime(prep);
                entity.setCookTime(cook);
                entity.setDescription(description);
                entity.setServes(serves);
                entity.setNutrients(nutrient);

                repo.save(entity);


        }
    }

    public void createRecipe(RecipeRequestDto dto) {

        RecipeEntity entity = new RecipeEntity();

        entity.setTitle(dto.getTitle());
        entity.setCuisine(dto.getCuisine());
        int prep = dto.getPrepTime();
        int cook = dto.getCookTime();


        entity.setPrepTime(prep);
        entity.setCookTime(cook);

        entity.setTotalTime(prep + cook);

        entity.setRating(dto.getRating());
        entity.setDescription(dto.getDescription());
        entity.setServes(dto.getServes());

        Nutrient nutrient=dto.getNutrients();
        entity.setNutrients(nutrient);

         repo.save(entity);
    }

    public List<RecipeEntity> getTopRecipes(int limit) {

        Pageable pageable = PageRequest.of(0, limit);

        return repo.findAllByOrderByRatingDesc(pageable);
    }

}
