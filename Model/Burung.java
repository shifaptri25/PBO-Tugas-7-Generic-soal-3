package Model;

public class Burung extends Animal {
    public Burung(String name, int age, double price) {
        super(name, age, price);
    }
    
    @Override
    public void makeSound() {
        System.out.println("Cit cit!");
    }

    @Override
    public void eat() {
        System.out.println(getName() + " makan biji...");
    }

    @Override
    public double calculateDiscount(double percentage) {
        return getPrice() - (getPrice() * percentage / 100);
    }

    @Override
    public boolean isAvailable() {
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println("Burung: " + getName() + ", Umur: " + getAge() + ", Harga: " + getPrice());
    }
}