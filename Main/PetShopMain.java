package Main;

import Model.*;
import Service.*;

public class PetShopMain {
    public static void main(String[] args) {
        System.out.println("🐾 PETSHOP OOP SYSTEM 🐾");
        System.out.println("=".repeat(60));
        
        PetShopService<Animal> shop = new PetShopService<>();
        
        Anjing anjing1 = new Anjing("Buddy", 2, 1500000);
        Kucing kucing1 = new Kucing("Mimi", 1, 800000);
        Burung burung1 = new Burung("Tweety", 1, 500000);
        
        shop.addPet(anjing1);
        shop.addPet(kucing1);
        shop.addPet(burung1);
        
        shop.makeAllSound();
        shop.showInventory();
        
        shop.sell(0, "Budi");
        shop.showInventory();
    }
}