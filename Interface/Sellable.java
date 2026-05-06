package Interface;

public interface Sellable {
    double calculateDiscount(double percentage);
    boolean isAvailable();
    void displayInfo();
}
