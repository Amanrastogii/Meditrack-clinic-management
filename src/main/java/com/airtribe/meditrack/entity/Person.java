package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.util.Validator;

import java.util.Objects;

public abstract class Person {

    private static int totalPersons = 0;   // static variable (shared)
    private String id;                     // instance variable
    private String name;
    private int age;

    // Static block
    static {
        System.out.println("Person class loaded...");
    }

    public Person(String id, String name, int age) {
        Validator.validateName(name);
        Validator.validateAge(age);

        this.id = id;
        this.name = name;
        this.age = age;
        totalPersons++;
    }

    // Getters
    public String getId() { return id; }

    public String getName() { return name; }

    public int getAge() { return age; }

    // Setter with validation
    public void setName(String name) {
        Validator.validateName(name);
        this.name = name;
    }

    public void setAge(int age) {
        Validator.validateAge(age);
        this.age = age;
    }

    public static int getTotalPersons() {
        return totalPersons;
    }

    // equals & hashCode (important for HashMap, HashSet)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return id.equals(person.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
