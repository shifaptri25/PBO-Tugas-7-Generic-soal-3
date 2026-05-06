package Model;

import Interface.Sellable;

public abstract class Animal implements Sellable {

    private String name;
    private int age;
    private double price;

    public Animal(String name, int age, double price) {
        this.name = name;
        this.age = age;
        this.price = price;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public double getPrice() { return price; }

    // ABSTRACT dari interface
    public abstract double calculateDiscount(double percentage);
    public abstract boolean isAvailable();
    public abstract void displayInfo();

    // abstract lain
    public abstract void makeSound();
    public abstract void eat();

    public void sleep() {
        System.out.println(name + " sedang tidur...");
    }
}