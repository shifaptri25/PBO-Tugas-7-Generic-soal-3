package Service;
import Model.*;
import java.util.*;

public class PetShopService<T extends Animal> {
    private List<T> inventory = new ArrayList<>();
    
    public void addPet(T pet) {
        inventory.add(pet);
        System.out.println("" + pet.getName() + " ditambahkan!");
    }
    
    public void makeAllSound() {
        System.out.println(" Suara Hewan:");
        for (T pet : inventory) {
            pet.makeSound();
        }
    }
    
    public void showInventory() {
        System.out.println("\n INVENTORY PETSHOP:");
        System.out.println("=".repeat(50));
        for (int i = 0; i < inventory.size(); i++) {
            System.out.println((i+1) + ". " + inventory.get(i));
            inventory.get(i).displayInfo();
        }
    }
    
    public void sell(int index, String customer) {
        if (index >= 0 && index < inventory.size()) {
            T pet = inventory.remove(index);
            double finalPrice = pet.calculateDiscount(10);
            System.out.println("\n JUAL: " + pet.getName());
            System.out.println("Pelanggan: " + customer);
            System.out.println("Harga: Rp " + finalPrice);
        }
    }
}