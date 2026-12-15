package food.restaurants;

public abstract class FoodItem {

    protected int itemId;
    protected String name;
    protected double price;
    protected String cuisine;

    public FoodItem(int itemId, String name, double price, String cuisine) {
        this.itemId = itemId;
        this.name = name;
        this.price = price;
        this.cuisine = cuisine;
    }

    public int getItemId() {
        return itemId;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public String getCuisine() {
        return cuisine;
    }

    public abstract void displayDetails();
}