package Model;

public class Anjing extends Animal {

    public Anjing(String name, int age, double price) {
        super(name, age, price);
    }

    @Override
    public void makeSound() {
        System.out.println("Guk guk!");
    }

    @Override
    public void eat() {
        System.out.println(getName() + " makan tulang...");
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
        System.out.println("Anjing: " + getName() + ", Umur: " + getAge() + ", Harga: " + getPrice());
    }
}