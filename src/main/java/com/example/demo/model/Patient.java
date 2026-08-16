package com.example.demo.model;

public class Patient {
    private long id;
    private String name;
    private String race;
    private String species;
    private String age;
    private String owner;

    public Patient() {
    }

    public Patient(long id, String name, String race, String species, String age, String owner) {
        this.id = id;
        this.name = name;
        this.race = race;
        this.species = species;
        this.age = age;
        this.owner = owner;
    }

    public String getName() {
        return name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRace() {
        return race;
    }

    public void setRace(String race) {
        this.race = race;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getOwner() {
        return owner;
    }

    public void setOwner(String owner) {
        this.owner = owner;
    }
}
