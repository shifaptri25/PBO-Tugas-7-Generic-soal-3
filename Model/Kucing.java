package Model;

public class Kucing extends Animal {
    public Kucing(String name, int age, double price) {
        super(name, age, price);
    }
    
    @Override
    public void makeSound() {
        System.out.println("Meow meow!");
    }

    @Override
    public void eat() {
        System.out.println(getName() + " makan ikan...");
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
        System.out.println("Kucing: " + getName() + ", Umur: " + getAge() + ", Harga: " + getPrice());
    }
}