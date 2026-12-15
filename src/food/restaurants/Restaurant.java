package food.restaurants;

import java.util.ArrayList;
import java.util.List;

public class Restaurant {

    private String name;
    private boolean open;
    private List<FoodItem> menu;

    public Restaurant(String name, boolean open) {

        this.name = name;
        this.open = open;
        this.menu = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public boolean isOpen() {
        return open;
    }

    public void setOpen(boolean open) {
        this.open = open;
    }

    public void addFoodItem(FoodItem item) {
        menu.add(item);
    }

    public void displayMenu() {

        System.out.println("\n--- " + name + " MENU ---");

        for (FoodItem item : menu) {
            item.displayDetails();
        }
    }

    // Method overloading: Search by price range
    public void searchMenu(double minPrice, double maxPrice) {

        System.out.println("\nItems within price range:");

        for (FoodItem item : menu) {

            if (item.getPrice() >= minPrice &&
                item.getPrice() <= maxPrice) {

                item.displayDetails();
            }
        }
    }

    // Method overloading: Search by cuisine
    public void searchMenu(String cuisine) {

        System.out.println("\nItems matching cuisine: " + cuisine);

        for (FoodItem item : menu) {

            if (item.getCuisine().equalsIgnoreCase(cuisine)) {
                item.displayDetails();
            }
        }
    }

    public FoodItem getItem(int id) {

        for (FoodItem item : menu) {

            if (item.getItemId() == id) {
                return item;
            }
        }

        return null;
    }
}