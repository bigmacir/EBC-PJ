package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Recipe {

    private String name;             // objektová proměnná
    private int preparationTime;     // primitivní proměnná
    private String[] ingredients;    // pole
    private Author author;           // vnořený objekt

    public static void main(String[] args) {
        List<Recipe> recipes = provideRecipes();


    }

    private static List<Recipe> provideRecipes() {
        List<Recipe> recipes = new ArrayList<>();
        recipes.add(new Recipe(
                "Palačinky",
                25,
                new String[]{"250 ml mléka", "2 vejce", "150 g mouky"},
                new Author("Zdeněk Pohlreich", "Česká republika")));
        recipes.add(new Recipe(
                "Špagety Carbonara",
                30,
                new String[]{"200 g špaget", "100 g slaniny", "2 vejce", "50 g parmazánu"},
                new Author("Gordon Ramsay", "Spojené království")));
        recipes.add(new Recipe(
                "Jablečný závin",
                60,
                new String[]{"500 g listového těsta", "4 jablka", "50 g cukru", "skořice"},
                new Author("Massimo Bottura", "Itálie")));
        return recipes;
    }

    public Recipe(String name,
                  int preparationTime,
                  String[] ingredients,
                  Author author) {
        this.name = name;
        this.preparationTime = preparationTime;
        this.ingredients = ingredients;
        this.author = author;
    }

    public String getName() {
        return name;
    }

    public int getPreparationTime() {
        return preparationTime;
    }

    public String[] getIngredients() {
        return ingredients;
    }

    public Author getAuthor() {
        return author;
    }


    @Override
    public String toString() {
        return "Recipe{" +
                "name='" + name + '\'' +
                ", preparationTime=" + preparationTime +
                ", ingredients=" + Arrays.toString(ingredients) +
                ", author=" + author +
                '}';
    }
}

class Author {

    private String name;
    private String country;

    public Author(String name,
                  String country) {
        this.name = name;
        this.country = country;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    @Override
    public String toString() {
        return "Author{" +
                "name='" + name + '\'' +
                ", country='" + country + '\'' +
                '}';
    }
}

